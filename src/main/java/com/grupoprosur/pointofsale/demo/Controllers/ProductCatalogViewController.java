package com.grupoprosur.pointofsale.demo.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductCatalogViewController {

    @GetMapping("/products")
    public String viewProduct() {
        return "product";
    }
}
