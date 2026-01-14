package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers;

import org.springframework.stereotype.Component;

import com.grupoprosur.pointofsale.demo.ApplicationLayer.UpdateMapper;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.ProductRequestDTO;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.RecipeItemRequestDTO;
import com.grupoprosur.pointofsale.demo.Models.InputModel;
import com.grupoprosur.pointofsale.demo.Models.ProductModel;
import com.grupoprosur.pointofsale.demo.Models.RecipeItemModel;

@Component
public class ProductUpdateMapper implements UpdateMapper<ProductRequestDTO, ProductModel> {

    @Override
    public ProductModel update(ProductRequestDTO dto, ProductModel entity) {
        if (dto == null || entity == null) {
            return entity;
        }

        entity.setProductName(dto.getProductName());
        entity.setUnitPrice(dto.getUnitPrice());
        entity.setDescription(dto.getDescription());
        entity.setLimitStock(dto.getLimitStock());
        entity.setUnitMeasurement(dto.getUnitMeasurement());
        entity.setContent(dto.getContent());
        entity.setComposite(dto.isComposite());
        entity.setImagePath(dto.getFilePath());

        return entity;
    }

    
}
