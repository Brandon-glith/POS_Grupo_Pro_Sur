package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers;

import org.springframework.stereotype.Component;

import com.grupoprosur.pointofsale.demo.ApplicationLayer.EntityDTOMapper;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.ProductResponseDTO;
import com.grupoprosur.pointofsale.demo.Models.ProductModel;

@Component
public class ProductResponseDTOMapper implements EntityDTOMapper<ProductResponseDTO, ProductModel> {

    @Override
    public ProductResponseDTO convertToDTO(ProductModel productModel) {
        if (productModel == null) {
            return null;
        }
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();

        productResponseDTO.setId(productModel.getId());
        productResponseDTO.setProductName(productModel.getProductName());
        productResponseDTO.setDescription(productModel.getDescription());
        productResponseDTO.setUnitPrice(productModel.getUnitPrice());
        productResponseDTO.setImagePath(productModel.getImagePath());
        productResponseDTO.setStock(productModel.getStock());
        productResponseDTO.setComposite(productModel.isComposite());
        return productResponseDTO;
    }

}
