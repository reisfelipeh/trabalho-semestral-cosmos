package br.com.MemoriaInfantil.memoria_api.service;

import br.com.MemoriaInfantil.memoria_api.model.Animal;
import br.com.MemoriaInfantil.memoria_api.repository.AnimalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AnimalService {
    private final AnimalRepository repository;
    public AnimalService(AnimalRepository repository) { this.repository = repository; }

    public List<Animal> listar() { return repository.findAll(); }
    public Animal buscar(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Animal nao encontrado: " + id));
    }
    @Transactional
    public Animal criar(Animal animal) {
        validar(animal);
        animal.setId(null);
        return repository.save(animal);
    }
    @Transactional
    public Animal atualizar(Integer id, Animal dados) {
        Animal atual = buscar(id);
        validar(dados);
        atual.setNome(dados.getNome());
        atual.setImagem(dados.getImagem());
        return repository.save(atual);
    }
    @Transactional
    public void excluir(Integer id) { repository.delete(buscar(id)); }

    private void validar(Animal animal) {
        if (animal.getNome() == null || animal.getNome().isBlank())
            throw new IllegalArgumentException("O nome do animal e obrigatorio.");
        if (animal.getImagem() == null || animal.getImagem().isBlank())
            throw new IllegalArgumentException("O caminho da imagem e obrigatorio.");
    }
}
