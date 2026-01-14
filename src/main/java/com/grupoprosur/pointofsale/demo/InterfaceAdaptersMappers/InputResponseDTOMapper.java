package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers;

import org.springframework.stereotype.Component;

import com.grupoprosur.pointofsale.demo.ApplicationLayer.EntityDTOMapper;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.InputResponseDTO;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.InputRequestDTO;
import com.grupoprosur.pointofsale.demo.Models.InputModel;

@Component
public class InputResponseDTOMapper implements EntityDTOMapper<InputResponseDTO, InputModel> {

        @Override
        public InputResponseDTO convertToDTO(InputModel inputModel) {
                InputResponseDTO inputDTO = new InputResponseDTO();
                inputDTO.setId(
                                inputModel.getId());
                inputDTO.setIngredietName(
                                inputModel.getIngredietName());
                inputDTO.setStock(
                                inputModel.getStock());
                inputDTO.setUnitMeasurement(
                                inputModel.getUnitMeasurement());
                inputDTO.setUnitPrice(
                                inputModel.getUnitPrice());
                inputDTO.setImagePath(
                                inputModel.getImagePath());
                inputDTO.setActive(
                                inputModel.isActive());
                inputDTO.setInputType(
                                inputModel.getInputType() != null ? inputModel
                                                .getInputType()
                                                .name() : null);
                inputDTO.setContent(inputModel.getContent());
                return inputDTO;
        }

}
