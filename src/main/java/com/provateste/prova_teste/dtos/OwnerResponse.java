package com.provateste.prova_teste.dtos;

public record OwnerResponse(
    Long id,
    String name,
    String phone,
    String address,
    String email
) {}
