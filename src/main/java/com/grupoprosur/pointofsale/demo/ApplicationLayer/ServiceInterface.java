package com.grupoprosur.pointofsale.demo.ApplicationLayer;

import java.util.List;

import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.InputRequestDTO;
import com.grupoprosur.pointofsale.demo.Models.InputModel;

public interface ServiceInterface<RequestDTO, ResponseDTO> {
    // Para Crear y Editar (el mismo sirve si manejas bien el ID)
    ResponseDTO save(RequestDTO dto);

    // Para la tabla principal del módulo de administración
    List<ResponseDTO> findAllActive();

    // VITAL: Para cuando quieras cargar los datos en el formulario de "Editar"
    ResponseDTO findById(Long id);

    // Opcional pero recomendado: Para el botón de eliminar
    void delete(Long id);

    ResponseDTO update(Long id, RequestDTO dto);
}
