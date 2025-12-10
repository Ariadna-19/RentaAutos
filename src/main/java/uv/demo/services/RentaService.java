/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.services;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uv.demo.models.Renta;
import uv.demo.models.Vehiculo;
import uv.demo.repositories.RentaRepository;
import uv.demo.repositories.VehiculoRepository;

/**
 *
 * @author ariadna
 */
@Service
public class RentaService {

    @Autowired
    private RentaRepository repo;

    @Autowired
    private VehiculoRepository vehiculoRepo;

    public List<Renta> listar() {
        return repo.findAll();
    }

    public Renta buscar(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Crear renta (auto se marca como RENTADO)
    public void crearRenta(Renta r) {
        Vehiculo auto = r.getVehiculo();

        // Precio del día que tenía en ese momento
        r.setPrecioDiaMomentoRenta(auto.getPrecioDiario());

        // Cambiar estado del auto
        auto.getEstado().setId(2); // 2 = RENTADO
        vehiculoRepo.save(auto);

        repo.save(r);
    }

    // Registrar devolución
    public void registrarDevolucion(Renta r) {
        Renta original = repo.findById(r.getId()).orElseThrow();

        original.setFechaDevolucionReal(r.getFechaDevolucionReal());

        // CALCULAR MONTO: días reales
        long dias = Duration.between(
                original.getFechaInicio(),
                original.getFechaDevolucionReal()
        ).toDays();

        if (dias == 0) dias = 1; // mínimo un día

        BigDecimal total = original.getPrecioDiaMomentoRenta()
                .multiply(BigDecimal.valueOf(dias));

        original.setImporteTotal(total);

        // Cambiar auto a DISPONIBLE
        Vehiculo v = original.getVehiculo();
        v.getEstado().setId(1); // 1 = DISPONIBLE
        vehiculoRepo.save(v);

        repo.save(original);
    }
}
