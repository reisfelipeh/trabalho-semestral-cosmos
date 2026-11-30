document.getElementById("formLogin").addEventListener("submit", async (event) => {
    event.preventDefault();
    const mensagem = document.getElementById("mensagemLogin");
    mensagem.textContent = "Entrando...";
    try {
        const usuario = await api("/usuarios/login", {
            method: "POST",
            body: JSON.stringify({
                email: document.getElementById("email").value,
                senha: document.getElementById("senha").value
            })
        });
        sessionStorage.setItem("usuario", JSON.stringify(usuario));
        window.location.href = "../Home/index.html";
    } catch (erro) { mensagem.textContent = "usuario ou senha incorretas"; }
});
