// Altere esta URL caso a API esteja em outra maquina/porta.
const API_BASE_URL = "http://localhost:8080/api";

async function api(caminho, opcoes = {}) {
    const resposta = await fetch(`${API_BASE_URL}${caminho}`, {
        ...opcoes,
        headers: { "Content-Type": "application/json", ...(opcoes.headers || {}) }
    });
    if (resposta.status === 204) return null;
    const dados = await resposta.json().catch(() => ({}));
    if (!resposta.ok) throw new Error(dados.erro || `Erro HTTP ${resposta.status}`);
    return dados;
}

function usuarioLogado() {
    try { return JSON.parse(sessionStorage.getItem("usuario")); }
    catch { return null; }
}
