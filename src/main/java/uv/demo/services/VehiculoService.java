/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uv.demo.models.EstadoVehiculo;
import uv.demo.models.Modelo;
import uv.demo.models.Vehiculo;
import uv.demo.repositories.EstadoVehiculoRepository;
import uv.demo.repositories.ModeloRepository;
import uv.demo.repositories.VehiculoRepository;

/**
 *
 * @author ariadna
 */
@Service // Importante: Esto le dice a Spring que aquí hay lógica de negocio
public class VehiculoService {

    // Inyectamos los repositorios para poder usarlos
    @Autowired
    private VehiculoRepository vehiculoRepo;

    @Autowired
    private ModeloRepository modeloRepo;

    @Autowired
    private EstadoVehiculoRepository estadoRepo;

    // --- MÉTODOS DE LECTURA (SELECT) ---

    // 1. Para llenar la tabla principal de autos
    public List<Vehiculo> listarVehiculos() {
        return vehiculoRepo.findAll();
    }

    // 2. Para llenar el "Dropdown" (Select) de Modelos en el formulario
    public List<Modelo> listarModelos() {
        return modeloRepo.findAll();
    }

    // 3. Para saber qué estados existen (Disponible, Rentado...)
    public List<EstadoVehiculo> listarEstados() {
        return estadoRepo.findAll();
    }

    // --- MÉTODOS DE ESCRITURA (INSERT/UPDATE) ---

    public void guardar(Vehiculo vehiculo) {
        // REGLA DE NEGOCIO:
        // Si el usuario no eligió estado (es null), le asignamos "Disponible" (ID 1) por defecto
        if (vehiculo.getEstado() == null) {
            // Buscamos el estado con ID 1 en la BD
            EstadoVehiculo estadoDefault = estadoRepo.findById(1).orElse(null);
            vehiculo.setEstado(estadoDefault);
        }
        
        // Guardamos en la BD
        vehiculoRepo.save(vehiculo);
    }
    
    // --- MÉTODO DE BORRADO (DELETE) ---
    public void borrar(Integer id) {
        vehiculoRepo.deleteById(id);
    }
    
    // --- BUSCAR POR ID (Para editar) ---
    public Vehiculo buscarPorId(Integer id) {
        return vehiculoRepo.findById(id).orElse(null);
    }
}
