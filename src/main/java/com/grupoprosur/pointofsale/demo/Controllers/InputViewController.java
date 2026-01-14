package com.grupoprosur.pointofsale.demo.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InputViewController {

    @GetMapping("/inputs")
    public String viewInputsPage() {
        return "input";
    }
}
