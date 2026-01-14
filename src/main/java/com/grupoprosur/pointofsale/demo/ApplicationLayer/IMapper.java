package com.grupoprosur.pointofsale.demo.ApplicationLayer;

public interface IMapper<TDTO, TOutput> {

    TOutput convertToEntity(TDTO dto);
}
