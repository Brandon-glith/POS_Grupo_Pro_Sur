package com.grupoprosur.pointofsale.demo.ApplicationLayer;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grupoprosur.pointofsale.demo.Models.ProductModel;
import com.grupoprosur.pointofsale.demo.Models.RecipeItemModel;

public interface RecipeItemRepository extends JpaRepository<RecipeItemModel, Long> {

}
