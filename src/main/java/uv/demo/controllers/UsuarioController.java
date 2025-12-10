/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import uv.demo.models.Usuario;
import uv.demo.services.UsuarioService;

/**
 *
 * @author ariadna
 */
@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // Solo el ADMIN podrá ver esto (Lo configuraremos en Security)
    @GetMapping("/nuevo")
    public String formularioRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("listaRoles", usuarioService.listarRoles());
        return "usuarios-form";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(Usuario usuario) {
        usuarioService.registrar(usuario);
        return "redirect:/vehiculos"; // O redirigir a una lista de usuarios
    }
}
