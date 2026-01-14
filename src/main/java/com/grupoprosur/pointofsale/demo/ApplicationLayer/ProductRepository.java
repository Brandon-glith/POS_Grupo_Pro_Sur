package com.grupoprosur.pointofsale.demo.ApplicationLayer;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grupoprosur.pointofsale.demo.Models.InputModel;
import com.grupoprosur.pointofsale.demo.Models.ProductModel;

public interface ProductRepository extends JpaRepository<ProductModel, Long> {

}
