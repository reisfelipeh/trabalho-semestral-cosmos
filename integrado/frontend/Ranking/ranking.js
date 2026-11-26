const mensagem = document.getElementById("mensagem");
const areaRecordes = document.getElementById("recordes");

const dificuldades = ["facil", "medio", "dificil"];

function escapar(valor) {
    const elemento = document.createElement("div");
    elemento.textContent = valor ?? "";
    return elemento.innerHTML;
}

function formatarTempo(segundos) {
    const total = Number(segundos) || 0;
    const minutos = Math.floor(total / 60);
    const resto = total % 60;
    return `${String(minutos).padStart(2, "0")}:${String(resto).padStart(2, "0")}`;
}

function formatarData(data) {
    if (!data) return "";
    const dataValida = new Date(data);
    if (Number.isNaN(dataValida.getTime())) return "";
    return `Atualizado em ${dataValida.toLocaleDateString("pt-BR")}`;
}

function mostrarSemResultados() {
    mensagem.textContent = "Você ainda não possui recordes. Jogue uma partida para começar a registrar seus resultados!";
    mensagem.classList.remove("escondido", "erro");
}

async function carregarRecordes() {
    const usuario = usuarioLogado();

    if (!usuario || !usuario.id) {
        mensagem.innerHTML = 'Você precisa <a href="../Login/index.html">entrar na sua conta</a> para visualizar seus recordes.';
        mensagem.classList.remove("escondido", "erro");
        return;
    }

    document.getElementById("nomeUsuario").textContent = `Jogador: ${usuario.nome || "Usuário"}`;

    try {
        const resultados = await api(`/ranking/usuario/${encodeURIComponent(usuario.id)}`);

        if (!Array.isArray(resultados) || resultados.length === 0) {
            mostrarSemResultados();
            return;
        }

        const porDificuldade = new Map(resultados.map(resultado => [
            String(resultado.dificuldade || "").toLowerCase(),
            resultado
        ]));

        dificuldades.forEach(dificuldade => {
            const registro = porDificuldade.get(dificuldade);

            if (!registro) {
                document.getElementById(`tempo-${dificuldade}`).textContent = "--:--";
                document.getElementById(`tentativas-${dificuldade}`).textContent = "--";
                document.getElementById(`atualizado-${dificuldade}`).textContent = "Ainda sem resultado";
                return;
            }

            document.getElementById(`tempo-${dificuldade}`).textContent = formatarTempo(registro.melhorTempo);
            document.getElementById(`tentativas-${dificuldade}`).textContent = `${registro.menorTentativas} ${registro.menorTentativas === 1 ? "tentativa" : "tentativas"}`;
            document.getElementById(`atualizado-${dificuldade}`).textContent = formatarData(registro.atualizadoEm);
        });

        mensagem.classList.add("escondido");
        areaRecordes.classList.remove("escondido");
    } catch (erro) {
        mensagem.textContent = `Não foi possível carregar seus recordes: ${erro.message}`;
        mensagem.classList.remove("escondido");
        mensagem.classList.add("erro");
    }
}

carregarRecordes();
