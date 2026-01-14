package com.grupoprosur.pointofsale.demo.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grupoprosur.pointofsale.demo.ApplicationLayer.ServiceInterface;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.ProductResponseDTO;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.ProductRequestDTO;

@RestController
@RequestMapping("/admin/products")
public class ProductRegisterController {

    ///admin/products/save
    @Autowired
    ServiceInterface<ProductRequestDTO, ProductResponseDTO> productService;

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody ProductRequestDTO dto) {

        return ResponseEntity.ok(dto);
    }
}
