package mx.uaemex.fi.ingsoft2.parvadas.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "parvadas")
public class Parvada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    private Integer cantidad;

    private LocalDate fechaNacimiento;

    @ManyToOne
    @JoinColumn(name = "tipo_ave_id")
    private TipoAve tipoAve;

    @ManyToOne
    @JoinColumn(name = "gallinero_id")
    private Gallinero gallinero;

    public Parvada() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public TipoAve getTipoAve() {
        return tipoAve;
    }

    public void setTipoAve(TipoAve tipoAve) {
        this.tipoAve = tipoAve;
    }

    public Gallinero getGallinero() {
        return gallinero;
    }

    public void setGallinero(Gallinero gallinero) {
        this.gallinero = gallinero;
    }
}