package com.grupoprosur.pointofsale.demo.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductRegisterView {

    @GetMapping("/register-products")
    public String registerView() {
        return "product-form";
    }
}
