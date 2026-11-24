package br.com.MemoriaInfantil.memoria_api.controller;

import br.com.MemoriaInfantil.memoria_api.model.Animal;
import br.com.MemoriaInfantil.memoria_api.service.AnimalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/animais")
@CrossOrigin(origins = "*")
public class AnimalController {
    private final AnimalService service;
    public AnimalController(AnimalService service) { this.service = service; }

    @GetMapping
    public List<Animal> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Animal buscar(@PathVariable Integer id) { return service.buscar(id); }

    @PostMapping
    public ResponseEntity<Animal> criar(@RequestBody Animal animal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(animal));
    }

    @PutMapping("/{id}")
    public Animal atualizar(@PathVariable Integer id, @RequestBody Animal animal) {
        return service.atualizar(id, animal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
