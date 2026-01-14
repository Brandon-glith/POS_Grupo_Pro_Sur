package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.grupoprosur.pointofsale.demo.Models.InputType;

@Component
public class InputRequestDTO {

    private String ingredietName;
    private BigDecimal stock;
    private boolean active;
    private String imagePath;
    private String unitMeasurement;
    private BigDecimal content;
    private InputType inputType;
    private BigDecimal unitPrice;

    public String getIngredietName() {
        return ingredietName;
    }

    public void setIngredietName(String ingredietName) {
        this.ingredietName = ingredietName;
    }

    public BigDecimal getStock() {
        return stock;
    }

    public void setStock(BigDecimal stock) {
        this.stock = stock;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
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

    public InputType getInputType() {
        return inputType;
    }

    public void setInputType(InputType inputType) {
        this.inputType = inputType;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

}
