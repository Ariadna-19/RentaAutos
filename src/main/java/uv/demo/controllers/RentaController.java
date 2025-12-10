/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import uv.demo.models.Renta;
import uv.demo.services.ClienteService;
import uv.demo.services.RentaService;
import uv.demo.services.VehiculoService;

/**
 *
 * @author ariadna
 */
@Controller
@RequestMapping("/rentas")
public class RentaController {

    @Autowired private RentaService rentaService;
    @Autowired private VehiculoService vehiculoService;
    @Autowired private ClienteService clienteService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaRentas", rentaService.listar());
        return "rentas-lista";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("renta", new Renta());
        model.addAttribute("clientes", clienteService.listar());
        model.addAttribute("vehiculos", vehiculoService.listarVehiculos());
        return "rentas-form";
    }

    @PostMapping("/guardar")
    public String guardar(Renta renta) {
        rentaService.crearRenta(renta);
        return "redirect:/rentas";
    }

    @GetMapping("/devolver/{id}")
    public String devolver(@PathVariable Integer id, Model model) {
        model.addAttribute("renta", rentaService.buscar(id));
        return "rentas-devolver";
    }

    @PostMapping("/devolver/guardar")
    public String guardarDevolucion(Renta renta) {
        rentaService.registrarDevolucion(renta);
        return "redirect:/rentas";
    }
}