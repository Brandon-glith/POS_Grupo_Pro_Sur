package com.grupoprosur.pointofsale.demo.ApplicationLayer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.grupoprosur.pointofsale.demo.Models.InputModel;
import com.grupoprosur.pointofsale.demo.Models.ProductModel;

import jakarta.transaction.Transactional;


@Repository
public interface InputRepository extends JpaRepository<InputModel, Long> {

    boolean existsByIngredietNameIgnoreCase(String ingredietName);
}
