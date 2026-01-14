package com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request;

import java.math.BigDecimal;

public class RecipeItemRequestDTO {

    private Long inputId;
    private BigDecimal quantity;

    public Long getInputId() {
        return inputId;
    }

    public void setId(Long inputId) {
        this.inputId = inputId;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

}
