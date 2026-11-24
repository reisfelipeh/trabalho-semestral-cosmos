package br.com.MemoriaInfantil.memoria_api.dto;

import java.time.LocalDateTime;

public record RankingResponse(Integer id, Integer usuarioId, String usuarioNome,
                              String dificuldade, Integer melhorTempo,
                              Integer menorTentativas, LocalDateTime atualizadoEm) {}
