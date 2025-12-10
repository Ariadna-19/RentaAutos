/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uv.demo.models.EstadoVehiculo;

/**
 *
 * @author ariadna
 */
@Repository
public interface EstadoVehiculoRepository extends JpaRepository<EstadoVehiculo, Integer> {
}
