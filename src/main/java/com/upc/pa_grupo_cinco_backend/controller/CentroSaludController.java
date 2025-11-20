package com.upc.pa_grupo_cinco_backend.controller;

import com.upc.pa_grupo_cinco_backend.dto.CentroSaludCalifDto;
import com.upc.pa_grupo_cinco_backend.dto.CentroSaludDto;
import com.upc.pa_grupo_cinco_backend.service.ICentroSaludService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/centros")
@RequiredArgsConstructor
public class CentroSaludController {

    private final ICentroSaludService service;

    @PostMapping
    public CentroSaludDto registrar(@RequestBody CentroSaludDto dto) {
        return service.registrar(dto);
    }

    @GetMapping
    public List<CentroSaludDto> listar() {
        return service.listarTodos();
    }

    @GetMapping("/calificacion")
    public List<CentroSaludCalifDto> listarConCalificacion() {
        return service.listarConCalificacion();
    }

    @GetMapping("/tipo/{tipo}")
    public List<CentroSaludDto> listarPorTipo(@PathVariable String tipo) {
        return service.listarPorTipo(tipo);
    }

    @GetMapping("/{codigo}/aprobado")
    public String verificarAprobado(@PathVariable Long codigo) {
        return service.verificarAprobado(codigo)
                ? "APROBADO"
                : "RECHAZADO";
    }

    @PatchMapping("/{codigo}")
    public CentroSaludDto actualizarNombre(@PathVariable Long codigo,
                                           @RequestBody CentroSaludDto dto) {
        return service.actualizarNombre(codigo, dto.getNombre());
    }
}
