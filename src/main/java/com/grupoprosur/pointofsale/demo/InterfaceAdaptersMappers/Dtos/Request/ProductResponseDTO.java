package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request;

import java.math.BigDecimal;

public class ProductResponseDTO {

    private Long id;
    private String productName;
    private String description;
    private BigDecimal unitPrice;
    private int avaibleStock;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getAvaibleStock() {
        return avaibleStock;
    }

    public void setAvaibleStock(int avaibleStock) {
        this.avaibleStock = avaibleStock;
    }

}
