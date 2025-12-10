/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uv.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 *
 * @author ariadna
 */
@Entity
@Table(name = "rentas")
public class Renta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // RELACIONES (Foreign Keys)
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "vehiculo_id", nullable = false)
    private Vehiculo vehiculo;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario; // ¿Qué empleado hizo la venta?

    @ManyToOne
    @JoinColumn(name = "estado_id", nullable = false)
    private EstadoRenta estado; // Activa, Finalizada...

    // FECHAS
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin_esperada", nullable = false)
    private LocalDateTime fechaFinEsperada;

    @Column(name = "fecha_devolucion_real")
    private LocalDateTime fechaDevolucionReal; // Null al principio

    // DINERO (El snapshot histórico)
    @Column(name = "precio_dia_momento_renta", nullable = false)
    private BigDecimal precioDiaMomentoRenta;

    @Column(name = "importe_total")
    private BigDecimal importeTotal; // Se calcula al final

    // KILOMETRAJE
    @Column(name = "kilometraje_inicial", nullable = false)
    private Integer kilometrajeInicial;

    @Column(name = "kilometraje_final")
    private Integer kilometrajeFinal; // Null al principio

    @Column(columnDefinition = "TEXT")
    private String notas;

    // CONSTRUCTOR VACÍO
    public Renta() {}
    
    // Getters y Setters...
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public void setVehiculo(Vehiculo vehiculo) { this.vehiculo = vehiculo; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public EstadoRenta getEstado() { return estado; }
    public void setEstado(EstadoRenta estado) { this.estado = estado; }
    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDateTime getFechaFinEsperada() { return fechaFinEsperada; }
    public void setFechaFinEsperada(LocalDateTime fechaFinEsperada) { this.fechaFinEsperada = fechaFinEsperada; }
    public LocalDateTime getFechaDevolucionReal() { return fechaDevolucionReal; }
    public void setFechaDevolucionReal(LocalDateTime fechaDevolucionReal) { this.fechaDevolucionReal = fechaDevolucionReal; }
    public BigDecimal getPrecioDiaMomentoRenta() { return precioDiaMomentoRenta; }
    public void setPrecioDiaMomentoRenta(BigDecimal precioDiaMomentoRenta) { this.precioDiaMomentoRenta = precioDiaMomentoRenta; }
    public BigDecimal getImporteTotal() { return importeTotal; }
    public void setImporteTotal(BigDecimal importeTotal) { this.importeTotal = importeTotal; }
    public Integer getKilometrajeInicial() { return kilometrajeInicial; }
    public void setKilometrajeInicial(Integer kilometrajeInicial) { this.kilometrajeInicial = kilometrajeInicial; }
    public Integer getKilometrajeFinal() { return kilometrajeFinal; }
    public void setKilometrajeFinal(Integer kilometrajeFinal) { this.kilometrajeFinal = kilometrajeFinal; }
    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
}
