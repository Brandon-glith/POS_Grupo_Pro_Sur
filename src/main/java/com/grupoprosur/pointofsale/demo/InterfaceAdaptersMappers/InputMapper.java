package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.grupoprosur.pointofsale.demo.ApplicationLayer.IMapper;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.InputRequestDTO;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.ProductRequestDTO;
import com.grupoprosur.pointofsale.demo.Models.InputModel;
import com.grupoprosur.pointofsale.demo.Models.ProductModel;

@Component
public class InputMapper implements IMapper<InputRequestDTO, InputModel> {

    @Override
    public InputModel convertToEntity(InputRequestDTO inputRequestDTO) {

        if (inputRequestDTO == null) {
            return null;
        }

        InputModel input = new InputModel();
        input.setIngredietName(inputRequestDTO.getIngredietName());
        input.setStock(inputRequestDTO.getStock());
        input.setActive(inputRequestDTO.isActive());
        input.setImagePath(inputRequestDTO.getImagePath());
        input.setUnitMeasurement(inputRequestDTO.getUnitMeasurement());
        input.setContent(inputRequestDTO.getContent());
        input.setInputType(inputRequestDTO.getInputType());
        input.setUnitPrice(inputRequestDTO.getUnitPrice());
        input.setDateOfEntry(LocalDateTime.now());
        return input;
    }

}
