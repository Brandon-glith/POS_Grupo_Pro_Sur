package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos;

import java.math.BigDecimal;

public class InputResponseDTO {

    private Long id;
    private String ingredietName;
    private BigDecimal stock;
    private String unitMeasurement;
    private BigDecimal content;
    private BigDecimal unitPrice;
    private String imagePath;
    private String inputType;
    private boolean active;
    private String dateOfEntryFormatted;

    public Long getId() {
        return id;
    }

    

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getUnitMeasurement() {
        return unitMeasurement;
    }

    public void setUnitMeasurement(String unitMeasurement) {
        this.unitMeasurement = unitMeasurement;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getInputType() {
        return inputType;
    }

    public void setInputType(String inputType) {
        this.inputType = inputType;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getDateOfEntryFormatted() {
        return dateOfEntryFormatted;
    }

    public void setDateOfEntryFormatted(String dateOfEntryFormatted) {
        this.dateOfEntryFormatted = dateOfEntryFormatted;
    }



    public BigDecimal getContent() {
        return content;
    }



    public void setContent(BigDecimal content) {
        this.content = content;
    }

}
