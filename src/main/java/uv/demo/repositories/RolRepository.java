/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uv.demo.models.Rol;

/**
 *
 * @author ariadna
 */
public interface RolRepository extends JpaRepository<Rol, Integer> {
}