package com.upc.pa_grupo_cinco_backend.service.impl;

import com.upc.pa_grupo_cinco_backend.dto.CentroSaludCalifDto;
import com.upc.pa_grupo_cinco_backend.dto.CentroSaludDto;
import com.upc.pa_grupo_cinco_backend.entity.CentroSaludEntity;
import com.upc.pa_grupo_cinco_backend.mapper.CentroSaludMapper;
import com.upc.pa_grupo_cinco_backend.repository.CentroSaludRepository;
import com.upc.pa_grupo_cinco_backend.service.ICentroSaludService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CentroSaludServiceImpl implements ICentroSaludService {

    private final CentroSaludRepository repository;
    private final CentroSaludMapper mapper;

    @Override
    public CentroSaludDto registrar(CentroSaludDto dto) {
        CentroSaludEntity saved = repository.save(mapper.toEntity(dto));
        return mapper.toSimpleDto(saved);
    }

    @Override
    public List<CentroSaludDto> listarTodos() {
        return mapper.toSimpleDtoList(repository.findAll());
    }

    @Override
    public List<CentroSaludCalifDto> listarConCalificacion() {
        return mapper.toCompleteDtoList(repository.findAll());
    }

    @Override
    public List<CentroSaludDto> listarPorTipo(String tipo) {
        return mapper.toSimpleDtoList(repository.findByTipo(tipo));
    }

    @Override
    public boolean verificarAprobado(Long codigo) {
        CentroSaludEntity e = repository.findById(codigo)
                .orElseThrow(() -> new RuntimeException("Centro no encontrado"));
        return e.estaAprobado();
    }

    @Override
    public CentroSaludDto actualizarNombre(Long codigo, String nombre) {
        CentroSaludEntity entity = repository.findById(codigo)
                .orElseThrow(() -> new RuntimeException("Centro no encontrado"));
        entity.setNombre(nombre);
        return mapper.toSimpleDto(repository.save(entity));
    }
}
