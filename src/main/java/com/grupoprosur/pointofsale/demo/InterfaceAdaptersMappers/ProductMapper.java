    package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers;

    import java.time.LocalDateTime;
    import java.util.ArrayList;

    import org.springframework.stereotype.Component;

    import com.grupoprosur.pointofsale.demo.ApplicationLayer.IMapper;
    import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.ProductRequestDTO;
    import com.grupoprosur.pointofsale.demo.Models.ProductModel;

    @Component
    public class ProductMapper implements IMapper<ProductRequestDTO, ProductModel> {

        @Override
        public ProductModel convertToEntity(ProductRequestDTO productRequestDTO) {

            if (productRequestDTO == null) {
                return null;
            }

            ProductModel product = new ProductModel();
            product.setProductName(productRequestDTO.getProductName());
            product.setUnitPrice(productRequestDTO.getUnitPrice());
            product.setDescription(productRequestDTO.getDescription());
            product.setLimitStock(productRequestDTO.getLimitStock());
            product.setUnitMeasurement(productRequestDTO.getUnitMeasurement());
            product.setContent(productRequestDTO.getContent());
            product.setComposite(productRequestDTO.isComposite());
            product.setImagePath(productRequestDTO.getFilePath());
            product.setRecipeItem(new ArrayList<>());
            product.setDateOfEntry(LocalDateTime.now());
            product.setActive(productRequestDTO.isActive());
            return product;
        }

    }
