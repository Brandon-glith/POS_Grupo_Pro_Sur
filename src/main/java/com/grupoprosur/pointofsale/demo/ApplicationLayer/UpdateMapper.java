package com.grupoprosur.pointofsale.demo.ApplicationLayer;

public interface UpdateMapper<DTO, ENTITY> {

    ENTITY update(DTO dto, ENTITY entity);
}
