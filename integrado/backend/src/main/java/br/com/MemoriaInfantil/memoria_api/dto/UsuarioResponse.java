package br.com.MemoriaInfantil.memoria_api.dto;

import java.time.LocalDateTime;

public record UsuarioResponse(Integer id, String nome, String email, LocalDateTime criadoEm) {}
