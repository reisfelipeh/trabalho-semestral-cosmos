package br.com.MemoriaInfantil.memoria_api.service;

import br.com.MemoriaInfantil.memoria_api.dto.RankingRequest;
import br.com.MemoriaInfantil.memoria_api.dto.RankingResponse;
import br.com.MemoriaInfantil.memoria_api.model.Ranking;
import br.com.MemoriaInfantil.memoria_api.model.Usuario;
import br.com.MemoriaInfantil.memoria_api.repository.RankingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RankingService {
    private static final List<String> DIFICULDADES = List.of("facil", "medio", "dificil");
    private final RankingRepository rankingRepository;
    private final UsuarioService usuarioService;

    public RankingService(RankingRepository rankingRepository, UsuarioService usuarioService) {
        this.rankingRepository = rankingRepository;
        this.usuarioService = usuarioService;
    }

    public List<RankingResponse> listarDoUsuario(Integer usuarioId) {
        usuarioService.obter(usuarioId);
        return rankingRepository.findByUsuario_IdOrderByDificuldadeAsc(usuarioId)
                .stream().map(this::paraResponse).toList();
    }

    public List<RankingResponse> listarGeral() {
        return rankingRepository.findAllByOrderByMelhorTempoAsc()
                .stream().map(this::paraResponse).toList();
    }

    @Transactional
    public RankingResponse registrarResultado(RankingRequest dados) {
        validar(dados);
        Usuario usuario = usuarioService.obter(dados.usuarioId());
        Ranking ranking = rankingRepository
                .findByUsuario_IdAndDificuldade(dados.usuarioId(), dados.dificuldade())
                .orElseGet(() -> {
                    Ranking novo = new Ranking();
                    novo.setUsuario(usuario);
                    novo.setDificuldade(dados.dificuldade());
                    novo.setMelhorTempo(dados.melhorTempo());
                    novo.setMenorTentativas(dados.menorTentativas());
                    return novo;
                });

        // Guarda separadamente o menor tempo e a menor quantidade de tentativas.
        if (dados.melhorTempo() < ranking.getMelhorTempo())
            ranking.setMelhorTempo(dados.melhorTempo());
        if (dados.menorTentativas() < ranking.getMenorTentativas())
            ranking.setMenorTentativas(dados.menorTentativas());

        return paraResponse(rankingRepository.save(ranking));
    }

    @Transactional
    public void excluir(Integer id) {
        Ranking ranking = rankingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Registro de ranking nao encontrado: " + id));
        rankingRepository.delete(ranking);
    }

    private void validar(RankingRequest d) {
        if (d == null || d.usuarioId() == null)
            throw new IllegalArgumentException("O usuarioId e obrigatorio.");
        if (d.dificuldade() == null || !DIFICULDADES.contains(d.dificuldade().toLowerCase()))
            throw new IllegalArgumentException("Dificuldade deve ser facil, medio ou dificil.");
        if (d.melhorTempo() == null || d.melhorTempo() < 0)
            throw new IllegalArgumentException("O tempo deve ser maior ou igual a zero.");
        if (d.menorTentativas() == null || d.menorTentativas() < 0)
            throw new IllegalArgumentException("As tentativas devem ser maiores ou iguais a zero.");
    }
    private RankingResponse paraResponse(Ranking r) {
        return new RankingResponse(r.getId(), r.getUsuario().getId(), r.getUsuario().getNome(),
                r.getDificuldade(), r.getMelhorTempo(), r.getMenorTentativas(), r.getAtualizadoEm());
    }
}
