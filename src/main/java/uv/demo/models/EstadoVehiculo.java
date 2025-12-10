/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package uv.demo.models; // Asegúrate de que tu paquete se llame así

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id; // <-- TE FALTABA ESTA IMPORTACIÓN
import jakarta.persistence.Table;

/**
 *
 * @author ariadna
 */
@Entity
@Table(name = "estados_vehiculo")
public class EstadoVehiculo {

    @Id // <-- AQUÍ ESTABA EL ERROR
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50, unique = true)
    private String nombre; // Disponible, Rentado, Mantenimiento

    private String descripcion;

    // Constructores
    public EstadoVehiculo() {}
    public EstadoVehiculo(Integer id) { this.id = id; }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}