package co.sena.cimm.adso.vacunacion.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Cuando el usuario entra a http://localhost:8080/
    // lo redirige automáticamente a /pacientes
    @GetMapping("/")
    public String home() {
        return "redirect:/pacientes";
    }
}