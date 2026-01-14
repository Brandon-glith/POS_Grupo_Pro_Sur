package com.grupoprosur.pointofsale.demo.Models;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "recipe_item")
public class RecipeItemModel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  ProductModel product;

  @ManyToOne
  InputModel input;

  private BigDecimal quantityUsed;
}
