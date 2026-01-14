package com.grupoprosur.pointofsale.demo.ApplicationLayer;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.InputMapper;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.InputResponseDTOMapper;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.InputResponseDTO;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.InputRequestDTO;
import com.grupoprosur.pointofsale.demo.Models.InputModel;

@Service
public class InputService implements ServiceInterface<InputRequestDTO, InputResponseDTO> {

    @Autowired
    private InputMapper inputMapper;

    @Autowired
    private InputResponseDTOMapper inputResponseDTOMapper;

    @Autowired
    private InputRepository inputRepository;

    @Override
    public InputResponseDTO save(InputRequestDTO inputRequestDTO) {

        if (inputRepository.existsByIngredietNameIgnoreCase(inputRequestDTO.getIngredietName())) {
            throw new RuntimeException("Ya existe este insumo");
        }

        if (inputRequestDTO.getUnitPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Error: El precio unitario debe ser mayor a cero.");
        }

        if (inputRequestDTO.getStock().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Error: El stock no puede ser negativo.");
        }

        if (inputRequestDTO.getUnitPrice() == null || inputRequestDTO.getStock() == null) {
            throw new RuntimeException("El precio y el stock son obligatorios");
        }
        InputModel inputModel = inputMapper.convertToEntity(inputRequestDTO);
        InputModel saved = inputRepository.save(inputModel);

        return inputResponseDTOMapper.convertToDTO(saved);
    }

    @Override
    public List<InputResponseDTO> findAllActive() {
        return inputRepository.findAll().stream().filter(
                input -> input.isActive())
                .map(inputResponseDTOMapper::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public InputResponseDTO findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public void delete(Long id) {
        InputModel inputModel = inputRepository.findById(
                id).orElseThrow(
                        () -> new RuntimeException(
                                "Insumo no encontrado"));
        inputModel.setActive(false);
        inputRepository.save(inputModel);
    }

    @Override
    public InputResponseDTO update(Long id, InputRequestDTO dto) {
        InputModel inputModel = inputRepository.findById(id).orElseThrow(() -> new RuntimeException(
                "Insumo no encontrado"));

        inputModel.setIngredietName(dto.getIngredietName());
        inputModel.setStock(dto.getStock());
        inputModel.setUnitMeasurement(dto.getUnitMeasurement());
        inputModel.setUnitPrice(dto.getUnitPrice());
        inputModel.setInputType(dto.getInputType());
        inputModel.setContent(dto.getContent());
        inputModel.setImagePath(dto.getImagePath());

        return inputResponseDTOMapper.convertToDTO(
                inputRepository.save(
                        inputModel));
    }

}
