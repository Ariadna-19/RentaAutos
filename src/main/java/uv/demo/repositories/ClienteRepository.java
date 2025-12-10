/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uv.demo.models.Cliente;

/**
 *
 * @author ariadna
 */
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
