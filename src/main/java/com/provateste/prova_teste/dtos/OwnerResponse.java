package com.dogapi.dogapi.dtos;

public record OwnerResponse(
    Long id,
    String name,
    String phone,
    String address,
    String email
) {}
