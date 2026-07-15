package com.epsel.sig.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReclamoController {

    @GetMapping("/registrarReclamo")
    public String showRegistrarReclamo() {
        return "registrarReclamo.";
    }
}
