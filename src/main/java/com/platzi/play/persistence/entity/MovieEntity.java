package com.platzi.play.persistence.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "platzi_play_peliculas")
public class MovieEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Se autogenera sin repetir el id
    private Long id;

    //No puede ser nulleable y ademas el largo solo puede ser de 150 caracteres, es un nombre unico, no hay 2 iguales
    @Column(nullable = false, length = 150, unique = true)
    private String titulo;

    // no es nuleable, y la precision quiere decir que no puede haber un numero de mas de 3 cifras
    @Column(nullable = false, precision = 3)
    private Integer duracion;

    //No es nuleable y el largo solo puede ser de 40 caracteres
    @Column(nullable = false, length = 40)
    private String genero;

    // Le cambia el nombre para que no este en camelcase y este en (no recuerdo)
    @Column(name = "fecha_estreno")
    private LocalDate fechaEstreno;

    // Para que tenga una precision de 3 cifras, osea 3 numeros y ademas que la escala sean 2, osea 2 decimales
    //ejemplo 3,54 o  4,32
    @Column(precision = 3, scale = 2)
    private BigDecimal clasificacion;

    // no nulo y ademas que me diga si esta disponible o no, osea un solo caracter
    @Column(nullable = false, length = 1)
    private String estado;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(BigDecimal clasificacion) {
        this.clasificacion = clasificacion;
    }

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }
}
