package com.grupoprosur.pointofsale.demo.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "product")
public class ProductModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private BigDecimal unitPrice;
    private String description;
    private int stock;
    private int limitStock;

    @Column(name = "date_of_entry")
    private LocalDateTime dateOfEntry;

    private boolean active;
    private String imagePath;

    @Enumerated(EnumType.STRING)
    private ProductType productType;
    private boolean isComposite;
    private String unitMeasurement;
    private BigDecimal content;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<RecipeItemModel> recipeItem;
}
