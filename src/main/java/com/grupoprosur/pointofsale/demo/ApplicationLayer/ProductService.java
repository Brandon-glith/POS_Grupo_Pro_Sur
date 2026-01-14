package com.grupoprosur.pointofsale.demo.ApplicationLayer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.ProductResponseDTO;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.InputRequestDTO;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.ProductRequestDTO;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.RecipeItemRequestDTO;
import com.grupoprosur.pointofsale.demo.Models.InputModel;
import com.grupoprosur.pointofsale.demo.Models.ProductModel;
import com.grupoprosur.pointofsale.demo.Models.ProductType;
import com.grupoprosur.pointofsale.demo.Models.RecipeItemModel;

import jakarta.transaction.Transactional;

@Service
public class ProductService implements ServiceInterface<ProductRequestDTO, ProductResponseDTO> {

        @Autowired
        private ProductRepository productRepository;

        @Autowired
        private EntityDTOMapper<ProductResponseDTO, ProductModel> entityProductResponseDTOMapper;

        @Autowired
        private IMapper<ProductRequestDTO, ProductModel> responseDTOMapper;

        @Autowired
        private InputRepository inputRepository;

        @Autowired
        private UpdateMapper<ProductRequestDTO, ProductModel> updateMapper;

        @Transactional
        @Override
        public ProductResponseDTO save(ProductRequestDTO productRequestDTO) {
                ProductModel productModel = responseDTOMapper.convertToEntity(
                                productRequestDTO);

                if (productRequestDTO.isComposite() && productRequestDTO.getRecipe() != null) {
                        productModel.setProductType(ProductType.COMPUESTO);
                        for (RecipeItemRequestDTO itemDTO : productRequestDTO.getRecipe()) {
                                RecipeItemModel recipeItemModel = new RecipeItemModel();
                                InputModel inputModel = inputRepository.findById(
                                                itemDTO.getInputId()).orElseThrow(
                                                                () -> new RuntimeException(
                                                                                "Insumo no encontrado"));
                                recipeItemModel.setProduct(productModel);
                                recipeItemModel.setInput(inputModel);
                                recipeItemModel.setQuantityUsed(itemDTO.getQuantity());
                                productModel.getRecipeItem().add(recipeItemModel);
                        }
                } else {
                        productModel.setRecipeItem(new ArrayList<>());
                        productModel.setProductType(ProductType.SIMPLE);
                }

                return entityProductResponseDTOMapper.convertToDTO(
                                productRepository.save(productModel));
        }

        @Override
        public List<ProductResponseDTO> findAllActive() {
                return productRepository.findAll().stream().filter(
                                product -> product.isActive()).map(
                                                entityProductResponseDTOMapper::convertToDTO)
                                .collect(Collectors.toList());
        }

        @Override
        public ProductResponseDTO findById(Long id) {
                return entityProductResponseDTOMapper.convertToDTO(
                                productRepository.findById(id).orElseThrow(
                                                () -> new RuntimeException(
                                                                "Producto no encontrado")));
        }

        @Override
        public void delete(Long id) {
                ProductModel productModel = productRepository.findById(id).orElseThrow(
                                () -> new RuntimeException(
                                                "Producto no encontrado"));

                productModel.setActive(false);
                productRepository.save(productModel);
        }

        @Override
        public ProductResponseDTO update(Long id, ProductRequestDTO dto) {
                final ProductModel[] productModelWrapper = new ProductModel[1];
                productModelWrapper[0] = productRepository.findById(id).orElseThrow(
                                () -> new RuntimeException("Producto no encontrado"));

                productModelWrapper[0] = updateMapper.update(
                                dto, productModelWrapper[0]);

                if (productModelWrapper[0].isComposite()) {
                        productModelWrapper[0].getRecipeItem().clear();
                        productModelWrapper[0].setProductType(
                                        ProductType.COMPUESTO);
                        dto.getRecipe().forEach(itemDto -> {
                                InputModel input = inputRepository.findById(itemDto.getInputId()).orElseThrow();
                                RecipeItemModel newItem = new RecipeItemModel();
                                newItem.setInput(input);
                                newItem.setQuantityUsed(itemDto.getQuantity());
                                newItem.setProduct(productModelWrapper[0]);
                                productModelWrapper[0].getRecipeItem().add(newItem);
                        });
                } else {
                        productModelWrapper[0].setProductType(
                                        ProductType.SIMPLE);
                        productModelWrapper[0].setRecipeItem(new ArrayList<>());
                }

                return this.entityProductResponseDTOMapper.convertToDTO(
                                productRepository.save(
                                                productModelWrapper[0]));
        }

}
