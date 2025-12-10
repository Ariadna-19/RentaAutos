/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uv.demo.models.Cliente;
import uv.demo.repositories.ClienteRepository;

/**
 *
 * @author ariadna
 */
@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repo;

    public List<Cliente> listar() {
        return repo.findAll();
    }

    public Cliente buscar(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public void guardar(Cliente c) {
        repo.save(c);
    }
}
