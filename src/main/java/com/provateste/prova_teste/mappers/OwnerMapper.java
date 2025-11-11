package com.provateste.prova_teste.mappers;

import com.provateste.prova_teste.dtos.OwnerRequest;
import com.provateste.prova_teste.dtos.OwnerResponse;
import com.provateste.prova_teste.entities.Owner;

public class OwnerMapper {

    public static Owner toEntity(OwnerRequest request) {
        Owner o = new Owner();
        o.setName(request.name());
        o.setPhone(request.phone());
        o.setAddress(request.address());
        o.setEmail(request.email());
        return o;
    }

    public static OwnerResponse toResponse(Owner owner) {
        return new OwnerResponse(
            owner.getId(),
            owner.getName(),
            owner.getPhone(),
            owner.getAddress(),
            owner.getEmail()
        );
    }
}
