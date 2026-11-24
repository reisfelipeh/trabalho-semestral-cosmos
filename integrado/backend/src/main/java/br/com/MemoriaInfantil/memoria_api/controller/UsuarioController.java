package br.com.MemoriaInfantil.memoria_api.controller;

import br.com.MemoriaInfantil.memoria_api.dto.UsuarioRequest;
import br.com.MemoriaInfantil.memoria_api.dto.LoginRequest;
import br.com.MemoriaInfantil.memoria_api.dto.UsuarioResponse;
import br.com.MemoriaInfantil.memoria_api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {
    private final UsuarioService service;
    public UsuarioController(UsuarioService service) { this.service = service; }

    @GetMapping
    public List<UsuarioResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public UsuarioResponse buscar(@PathVariable Integer id) { return service.buscar(id); }

    @PostMapping
    public ResponseEntity<UsuarioResponse> criar(@RequestBody UsuarioRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dados));
    }

    @PostMapping("/login")
    public UsuarioResponse login(@RequestBody LoginRequest dados) {
        return service.autenticar(dados.email(), dados.senha());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
