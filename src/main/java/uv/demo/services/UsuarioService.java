/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uv.demo.models.Rol;
import uv.demo.models.Usuario;
import uv.demo.repositories.RolRepository;
import uv.demo.repositories.UsuarioRepository;

/**
 *
 * @author ariadna
 */
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepo;
    
    @Autowired
    private RolRepository rolRepo;

    public List<Usuario> listarUsuarios() {
        return usuarioRepo.findAll();
    }
    
    public List<Rol> listarRoles() {
        return rolRepo.findAll();
    }

    public void registrar(Usuario usuario) {
        // Aquí podrías validar que el usuario no exista ya
        // Como usamos NoOpPasswordEncoder, guardamos la contraseña tal cual
        usuarioRepo.save(usuario);
    }
}