//Variaveis
const NIVEIS = {
  1: { pares: 6, label: "Fácil" },
  2: { pares: 12, label: "Médio" },
  3: { pares: 18, label: "Difícil" }
};

const estado = {
  nivelAtual:        1,
  cartasNoTabuleiro: [],
  cartasSelecionadas: [],
  paresEncontrados:  0,
  totalPares:        0,
  bloqueado:         false,
};

var tentativas = 0;

let tempo = 0;
let cronometro = null;

let todas_Cartas = [];


const tabuleiro = document.getElementById("tabuleiro");
const mensagemVitoria = document.getElementById("mensagemVitoria");
const btnJogarNovamente = document.getElementById("btnJogarNovamente");
const botoesNivel = document.querySelectorAll(".btnNivel");

// Carrega os animais cadastrados no banco pela API Java.
async function carregarCartas() {
  const animais = await api("/animais");
  const validos = animais.filter(a => a.nome && a.nome.toLowerCase() !== "logo");
  if (validos.length < 18) throw new Error("Cadastre pelo menos 18 animais na tabela animais.");
  return validos.flatMap(animal => {
    const arquivo = (animal.imagem || "").split("/").pop();
    // Usa os arquivos que ja acompanham o frontend, sem depender de um caminho local do banco.
    const nomeArquivo = arquivo || `${animal.nome}.png`;
    const caminho = `../img/${nomeArquivo}`;
    return [
      { idCarta: `${animal.id}-img`, idAnimal: String(animal.id), tipo: "imagem", nome: null, imagem: caminho },
      { idCarta: `${animal.id}-txt`, idAnimal: String(animal.id), tipo: "texto", nome: animal.nome, imagem: null }
    ];
  });
}

//Embaralhamento
function embaralhar(array) {
  const copia = [...array];
  for (let i = copia.length - 1; i > 0; i--) {
    const j = Math.floor(Math.random() * (i + 1));
    [copia[i], copia[j]] = [copia[j], copia[i]];
  }
  return copia;
}

//Modelo de Niveis
function Nivel(todasAsCartas, nivel) {
  const config = NIVEIS[nivel];

  const cartasImagem = todasAsCartas.filter(c => c.tipo === "imagem");
  const cartasTexto = todasAsCartas.filter(c => c.tipo === "texto");

  const idsUnicos = [...new Set(todasAsCartas.map(c => c.idAnimal))];
  const idsSelecionados = embaralhar(idsUnicos).slice(0, config.pares);

  const imagensSelecionadas = cartasImagem.filter(c => idsSelecionados.includes(c.idAnimal));
  const textosSelecionados = cartasTexto.filter(c => idsSelecionados.includes(c.idAnimal));

  const cartasDoNivel = embaralhar([...imagensSelecionadas, ...textosSelecionados]);
  return { cartasDoNivel, totalPares: config.pares };
}

//Verificaçao de Par
function verificarPar(cartaA, cartaB) {
  return cartaA.dataset.idanimal === cartaB.dataset.idanimal;
}

//Placar
function atualizarPlacar() {
    const pontuacao = document.getElementById("placar");
    const tentativasHTML = document.getElementById("tentativas");

    if (pontuacao) {
        pontuacao.textContent = `Pares: ${estado.paresEncontrados} / ${estado.totalPares}`;
    }

    if (tentativasHTML) {
        tentativasHTML.textContent = `Tentativas: ${tentativas}`;
    }
}

//Cria o elemento de carta a partir dos dados vindos do JSON
const createElement = (tag, className) => {
  const element = document.createElement(tag);
  element.className = className;
  return element;
};

const createCard = (carta) => {
  const card = createElement("div", "card");
  const front = createElement("div", "face front");
  const back = createElement("div", "face back");

  card.dataset.idanimal = carta.idAnimal;
  card.dataset.idcarta = carta.idCarta;

  if (carta.tipo === "imagem") {
    back.style.backgroundImage = `url(${carta.imagem})`;
  } else {
    back.classList.add("textoCarta");
    back.textContent = carta.nome;
  }

  card.appendChild(front);
  card.appendChild(back);
  tabuleiro.appendChild(card);

  card.addEventListener("click", () => selecionarCarta(card));

  return card;
};

//Logica de seleçao e verificaçao de par
function selecionarCarta(card) {
  if (estado.bloqueado) return;
  if (card.classList.contains("revealCard")) return;
  if (card.classList.contains("encontrada")) return;
  if (estado.cartasSelecionadas.includes(card)) return;

  card.classList.add("revealCard");
  estado.cartasSelecionadas.push(card);

  if (estado.cartasSelecionadas.length === 2) {
    estado.bloqueado = true;
    const [cartaA, cartaB] = estado.cartasSelecionadas;
    tentativas += 1;
    atualizarPlacar();



    if (verificarPar(cartaA, cartaB)) {
      cartaA.classList.add("encontrada");
      cartaB.classList.add("encontrada");
      estado.paresEncontrados++;
      atualizarPlacar();
      estado.cartasSelecionadas = [];
      estado.bloqueado = false;

      if (estado.paresEncontrados === estado.totalPares) {
        mostrarVitoria();
      }
    } else {
      setTimeout(() => {
        cartaA.classList.remove("revealCard");
        cartaB.classList.remove("revealCard");
        estado.cartasSelecionadas = [];
        estado.bloqueado = false;
      }, 1200);
    }
  }
}

async function mostrarVitoria() {
  mensagemVitoria.classList.remove("escondido");
  clearInterval(cronometro);
  const areaRanking = document.getElementById("rankingResultado");
  const usuario = usuarioLogado();
  if (!usuario) {
    areaRanking.textContent = "Entre na sua conta para salvar seu resultado no ranking.";
    return;
  }
  const dificuldade = ({ 1: "facil", 2: "medio", 3: "dificil" })[estado.nivelAtual];
  try {
    await api("/ranking", { method: "POST", body: JSON.stringify({
      usuarioId: usuario.id, dificuldade, melhorTempo: tempo, menorTentativas: tentativas
    }) });
    areaRanking.textContent = "Resultado salvo no ranking!";
  } catch (erro) { areaRanking.textContent = `Nao foi possivel salvar o ranking: ${erro.message}`; }
}

//Inicia (ou reinicia) o jogo com o nivel escolhido
function iniciarJogo(nivel) {
  estado.nivelAtual = nivel;
  estado.cartasSelecionadas = [];
  estado.paresEncontrados = 0;
  estado.bloqueado = false;
  tentativas = 0;
  iniciarCronometro();

  tabuleiro.innerHTML = "";
  mensagemVitoria.classList.add("escondido");
  document.getElementById("rankingResultado").textContent = "";

  const { cartasDoNivel, totalPares } = Nivel(todas_Cartas, nivel);
  estado.cartasNoTabuleiro = cartasDoNivel;
  estado.totalPares = totalPares;

  cartasDoNivel.forEach(createCard);
  atualizarPlacar();

  botoesNivel.forEach(btn => {
    btn.classList.toggle("ativo", Number(btn.dataset.nivel) === nivel);
  });
}

//Eventos dos botões de nível e "jogar novamente"
botoesNivel.forEach(btn => {
  btn.addEventListener("click", () => iniciarJogo(Number(btn.dataset.nivel)));
});

btnJogarNovamente.addEventListener("click", () => iniciarJogo(estado.nivelAtual));

//Inicializaçao
async function iniciar() {
  todas_Cartas = await carregarCartas();
  iniciarJogo(estado.nivelAtual);
}
//Tempo
function iniciarCronometro() {
    clearInterval(cronometro);

    tempo = 0;

    cronometro = setInterval(() => {
        tempo++;

        let minutos = Math.floor(tempo / 60);
        let segundos = tempo % 60;

        document.getElementById("tempo").textContent =
            `Tempo: ${String(minutos).padStart(2, '0')}:${String(segundos).padStart(2, '0')}`;

    }, 1000);
}

iniciar().catch(erro => {
  console.error(erro);
  document.getElementById("tabuleiro").textContent = `Erro ao carregar os animais da API: ${erro.message}`;
});
