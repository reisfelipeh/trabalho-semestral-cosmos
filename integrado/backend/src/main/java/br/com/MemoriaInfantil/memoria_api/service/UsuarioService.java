package br.com.MemoriaInfantil.memoria_api.service;

import br.com.MemoriaInfantil.memoria_api.dto.UsuarioRequest;
import br.com.MemoriaInfantil.memoria_api.dto.UsuarioResponse;
import br.com.MemoriaInfantil.memoria_api.model.Usuario;
import br.com.MemoriaInfantil.memoria_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;
    public UsuarioService(UsuarioRepository repository) { this.repository = repository; }

    public List<UsuarioResponse> listar() {
        return repository.findAll().stream().map(this::paraResponse).toList();
    }
    public UsuarioResponse buscar(Integer id) { return paraResponse(obter(id)); }

    @Transactional
    public UsuarioResponse criar(UsuarioRequest dados) {
        validar(dados);
        if (repository.existsByEmail(dados.email()))
            throw new IllegalArgumentException("Ja existe um usuario com este e-mail.");
        Usuario usuario = new Usuario();
        usuario.setNome(dados.nome().trim());
        usuario.setEmail(dados.email().trim().toLowerCase());
        // A coluna recebe a senha informada. Antes de publicar o sistema, implemente hash de senha.
        usuario.setSenha(dados.senha());
        return paraResponse(repository.save(usuario));
    }
    @Transactional
    public void excluir(Integer id) { repository.delete(obter(id)); }

    public Usuario obter(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario nao encontrado: " + id));
    }
    public UsuarioResponse autenticar(String email, String senha) {
        if (email == null || email.isBlank() || senha == null || senha.isBlank())
            throw new IllegalArgumentException("Informe e-mail e senha.");
        Usuario usuario = repository.findByEmail(email.trim().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("E-mail ou senha incorretos."));
        // Compatibilidade com o esquema atual: a senha ainda esta armazenada sem hash.
        if (!usuario.getSenha().equals(senha))
            throw new IllegalArgumentException("E-mail ou senha incorretos.");
        return paraResponse(usuario);
    }

    private void validar(UsuarioRequest dados) {
        if (dados == null || dados.nome() == null || dados.nome().isBlank())
            throw new IllegalArgumentException("O nome e obrigatorio.");
        if (dados.email() == null || dados.email().isBlank())
            throw new IllegalArgumentException("O e-mail e obrigatorio.");
        if (dados.senha() == null || dados.senha().isBlank())
            throw new IllegalArgumentException("A senha e obrigatoria.");
        if (dados.nome().length() > 50 || dados.email().length() > 100 || dados.senha().length() > 255)
            throw new IllegalArgumentException("Um ou mais campos ultrapassam o tamanho permitido.");
    }
    private UsuarioResponse paraResponse(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNome(), u.getEmail(), u.getCriadoEm());
    }
}
