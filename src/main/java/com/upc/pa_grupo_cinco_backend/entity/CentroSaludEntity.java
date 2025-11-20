package com.upc.pa_grupo_cinco_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tbl_centro_salud")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CentroSaludEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    private String nombre;

    private String tipo;

    private int calInfra;

    private int calServicios;

    private boolean tieneAmbulancia;

    public double calcularCalificacion() {
        return (calInfra * 0.35) + (calServicios * 0.65);
    }

    public boolean estaAprobado() {
        return calcularCalificacion() >= 80;
    }
}
