const areaUsuario = document.getElementById("areaUsuario");
const usuario = usuarioLogado();
if (usuario) {
    areaUsuario.innerHTML = `<button id="sair">Sair</button>`;
    document.getElementById("sair").addEventListener("click", () => { sessionStorage.removeItem("usuario"); location.reload(); });
    nomeUsuario.innerHTML = `<p> ${escapar(usuario.nome)}</p>`;
    document.getElementById("sair").addEventListener("click", () => { sessionStorage.removeItem("usuario"); location.reload(); });
}
function escapar(valor) { const div = document.createElement("div"); div.textContent = valor ?? ""; return div.innerHTML; }
async function carregarRanking() {
    const lista = document.getElementById("listaRanking");
    try {
        const dados = await api("/ranking");
        lista.innerHTML = dados.slice(0, 10).map((r, i) => `<li>${escapar(r.usuarioNome)} — ${escapar(r.dificuldade)} — ${r.melhorTempo}s — ${r.menorTentativas} tentativas</li>`).join("") || "<li>Ainda nao ha resultados.</li>";
    } catch (e) { lista.innerHTML = `<li>${escapar(e.message)}</li>`; }
}
carregarRanking();
