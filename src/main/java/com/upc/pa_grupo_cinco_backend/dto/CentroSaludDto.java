package com.upc.pa_grupo_cinco_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CentroSaludDto {
    private Long codigo;
    private String nombre;
    private String tipo;
    private int calInfra;
    private int calServicios;
    private boolean tieneAmbulancia;
}
