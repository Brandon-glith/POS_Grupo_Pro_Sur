package com.grupoprosur.pointofsale.demo.ApplicationLayer;

public interface EntityDTOMapper<TDTO, TOutput> {

    TDTO convertToDTO(TOutput dto);
}
