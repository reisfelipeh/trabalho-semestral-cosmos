package br.com.MemoriaInfantil.memoria_api.repository;

import br.com.MemoriaInfantil.memoria_api.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {}
