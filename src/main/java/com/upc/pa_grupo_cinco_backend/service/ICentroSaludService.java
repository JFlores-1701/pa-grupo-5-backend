package com.upc.pa_grupo_cinco_backend.service;

import com.upc.pa_grupo_cinco_backend.dto.CentroSaludCalifDto;
import com.upc.pa_grupo_cinco_backend.dto.CentroSaludDto;

import java.util.List;

public interface ICentroSaludService {

    CentroSaludDto registrar(CentroSaludDto dto);

    List<CentroSaludDto> listarTodos();

    List<CentroSaludCalifDto> listarConCalificacion();

    List<CentroSaludDto> listarPorTipo(String tipo);

    boolean verificarAprobado(Long codigo);

    CentroSaludDto actualizarNombre(Long codigo, String nombre);
}
