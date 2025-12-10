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
import uv.demo.models.Vehiculo;
import uv.demo.services.VehiculoService;

/**
 *
 * @author ariadna
 */
@Controller
@RequestMapping("/vehiculos") // Todas las URLs empezarán con /vehiculos
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    // 1. LISTAR: Muestra la tabla con todos los autos
    @GetMapping
    public String listar(Model model) {
        // Pasamos la lista de autos al HTML
        model.addAttribute("listaVehiculos", vehiculoService.listarVehiculos());
        return "vehiculos-lista"; // Buscará el archivo vehiculos-lista.html
    }

    // 2. FORMULARIO: Muestra la pantalla para registrar nuevo auto
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        // Pasamos un objeto vacío para llenar datos
        model.addAttribute("vehiculo", new Vehiculo());
        
        // ¡IMPORTANTE! Pasamos las listas para los "Select" (Dropdowns)
        model.addAttribute("listaModelos", vehiculoService.listarModelos());
        model.addAttribute("listaEstados", vehiculoService.listarEstados());
        
        return "vehiculos-form"; // Buscará el archivo vehiculos-form.html
    }

    // 3. GUARDAR: Recibe los datos del formulario y los guarda en BD
    @PostMapping("/guardar")
    public String guardar(Vehiculo vehiculo) {
        vehiculoService.guardar(vehiculo);
        return "redirect:/vehiculos"; // Nos regresa a la lista
    }
}
