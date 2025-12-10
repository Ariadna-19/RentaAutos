/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author ariadna
 */
@Controller
public class LoginController {
    
    @GetMapping("/login")
    public String login() {
        return "login"; // Buscará login.html
    }
    
    // Si entran a la raíz (localhost:8080), los manda a vehículos
    @GetMapping("/")
    public String home() {
        return "redirect:/vehiculos";
    }
}