package com.Metro.org.controller;

import com.Metro.org.entity.Personal;
import com.Metro.org.service.PersonalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class LoginController {

    private final PersonalService personalService;

    public LoginController(PersonalService personalService) {
        this.personalService = personalService;
    }

    @GetMapping("/")
    public String index() {
        return "login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String autenticar(@RequestParam String email,
                             @RequestParam String password,
                             Model model) {

        Optional<Personal> usuario = personalService.findByEmail(email);

        if (usuario.isPresent() && usuario.get().getPassword().equals(password)) {
            return "redirect:/PaginaPrincipal";
        } else {
            model.addAttribute("error", "Correo o contraseña incorrectos");
            return "login";
        }
    }

    @GetMapping("/PaginaPrincipal")
    public String paginaPrincipal() {
        return "PaginaPrincipal";
    }

    @GetMapping("/mantenimiento")
    public String vistaMantenimiento() {
        return "mantenimiento";
    }
}