package com.upc.pa_grupo_cinco_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CentroSaludCalifDto extends CentroSaludDto {
    private double calificacion;
    private boolean aprobado;

    public CentroSaludCalifDto(long l, String hospitalLima, String hospital, int i, int i1, boolean b, double v, boolean b1) {
    }
}
