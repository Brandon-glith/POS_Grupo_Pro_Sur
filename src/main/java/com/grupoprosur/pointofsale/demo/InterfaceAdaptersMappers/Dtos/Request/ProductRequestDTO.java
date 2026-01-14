package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.grupoprosur.pointofsale.demo.Models.ProductType;

public class ProductRequestDTO {

    private String productName;
    private BigDecimal unitPrice;
    private String description;
    private int limitStock;
    private String unitMeasurement;
    private BigDecimal content;
    @JsonProperty("isComposite") 
    private boolean isComposite;
    private String filePath;
    private boolean active;

    private List<RecipeItemRequestDTO> recipe;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getLimitStock() {
        return limitStock;
    }

    public void setLimitStock(int limitStock) {
        this.limitStock = limitStock;
    }

    public String getUnitMeasurement() {
        return unitMeasurement;
    }

    public void setUnitMeasurement(String unitMeasurement) {
        this.unitMeasurement = unitMeasurement;
    }

    public BigDecimal getContent() {
        return content;
    }

    public void setContent(BigDecimal content) {
        this.content = content;
    }

    

    public boolean isComposite() {
        return isComposite;
    }

    public void setComposite(boolean isComposite) {
        this.isComposite = isComposite;
    }

    public List<RecipeItemRequestDTO> getRecipe() {
        return recipe;
    }

    public void setRecipe(List<RecipeItemRequestDTO> recipe) {
        this.recipe = recipe;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }


    

}
