package br.com.MemoriaInfantil.memoria_api.repository;

import br.com.MemoriaInfantil.memoria_api.model.Ranking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RankingRepository extends JpaRepository<Ranking, Integer> {
    List<Ranking> findByUsuario_IdOrderByDificuldadeAsc(Integer usuarioId);
    Optional<Ranking> findByUsuario_IdAndDificuldade(Integer usuarioId, String dificuldade);
    List<Ranking> findAllByOrderByMelhorTempoAsc();
}
