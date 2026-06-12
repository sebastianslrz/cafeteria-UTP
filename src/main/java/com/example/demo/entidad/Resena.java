package com.example.demo.entidad;

import jakarta.persistence.*;

@Entity
@Table(name = "resena")
public class Resena {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_resena")
    private Integer idResena;

    @Column(name = "calificacion_plato")
    private Integer calificacionPlato;

    @Column(name = "calificacion_servicio")
    private Integer calificacionServicio;

    @ManyToOne
    @JoinColumn(name = "id_detalle")
    private DetalleMenu detalleMenu;

    public Resena() {
    }

    public Integer getIdResena() {
        return idResena;
    }

    public void setIdResena(Integer idResena) {
        this.idResena = idResena;
    }

    public Integer getCalificacionPlato() {
        return calificacionPlato;
    }

    public void setCalificacionPlato(Integer calificacionPlato) {
        this.calificacionPlato = calificacionPlato;
    }

    public Integer getCalificacionServicio() {
        return calificacionServicio;
    }

    public void setCalificacionServicio(Integer calificacionServicio) {
        this.calificacionServicio = calificacionServicio;
    }

    public DetalleMenu getDetalleMenu() {
        return detalleMenu;
    }

    public void setDetalleMenu(DetalleMenu detalleMenu) {
        this.detalleMenu = detalleMenu;
    }
}