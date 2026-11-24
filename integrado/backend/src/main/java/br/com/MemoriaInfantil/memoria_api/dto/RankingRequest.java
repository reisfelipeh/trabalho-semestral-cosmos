package br.com.MemoriaInfantil.memoria_api.dto;

public record RankingRequest(Integer usuarioId, String dificuldade,
                             Integer melhorTempo, Integer menorTentativas) {}
