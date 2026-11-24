package br.com.MemoriaInfantil.memoria_api.controller;

import br.com.MemoriaInfantil.memoria_api.dto.RankingRequest;
import br.com.MemoriaInfantil.memoria_api.dto.RankingResponse;
import br.com.MemoriaInfantil.memoria_api.service.RankingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ranking")
@CrossOrigin(origins = "*")
public class RankingController {
    private final RankingService service;
    public RankingController(RankingService service) { this.service = service; }

    @GetMapping("/usuario/{usuarioId}")
    public List<RankingResponse> listarDoUsuario(@PathVariable Integer usuarioId) {
        return service.listarDoUsuario(usuarioId);
    }

    @GetMapping
    public List<RankingResponse> listarGeral() { return service.listarGeral(); }

    @PostMapping
    public ResponseEntity<RankingResponse> registrar(@RequestBody RankingRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrarResultado(dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
