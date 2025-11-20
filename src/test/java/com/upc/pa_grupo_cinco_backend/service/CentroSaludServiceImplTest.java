package com.upc.pa_grupo_cinco_backend.service;

import com.upc.pa_grupo_cinco_backend.dto.CentroSaludCalifDto;
import com.upc.pa_grupo_cinco_backend.dto.CentroSaludDto;
import com.upc.pa_grupo_cinco_backend.entity.CentroSaludEntity;
import com.upc.pa_grupo_cinco_backend.mapper.CentroSaludMapper;
import com.upc.pa_grupo_cinco_backend.repository.CentroSaludRepository;
import com.upc.pa_grupo_cinco_backend.service.impl.CentroSaludServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CentroSaludServiceImplTest {

    @Mock
    private CentroSaludRepository repository;

    @Mock
    private CentroSaludMapper mapper;

    @InjectMocks
    private CentroSaludServiceImpl service;

    private CentroSaludEntity entity;
    private CentroSaludDto dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        entity = new CentroSaludEntity();
        entity.setCodigo(1L);
        entity.setNombre("Hospital Lima");
        entity.setTipo("Hospital");
        entity.setCalInfra(90);
        entity.setCalServicios(85);
        entity.setTieneAmbulancia(true);

        dto = new CentroSaludDto(1L, "Hospital Lima", "Hospital", 90, 85, true);
    }

    @Test
    void testRegistrar() {
        when(mapper.toEntity(dto)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toSimpleDto(entity)).thenReturn(dto);

        CentroSaludDto result = service.registrar(dto);

        assertNotNull(result);
        assertEquals("Hospital Lima", result.getNombre());
        verify(repository, times(1)).save(entity);
    }

    @Test
    void testListarTodos() {
        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toSimpleDtoList(List.of(entity))).thenReturn(List.of(dto));

        List<CentroSaludDto> result = service.listarTodos();

        assertEquals(1, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testListarConCalificacion() {
        CentroSaludCalifDto califDto = new CentroSaludCalifDto(
                1L, "Hospital Lima", "Hospital", 90, 85, true, 88.25, true
        );

        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toCompleteDtoList(List.of(entity))).thenReturn(List.of(califDto));

        List<CentroSaludCalifDto> result = service.listarConCalificacion();

        assertEquals(1, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testListarPorTipo() {
        when(repository.findByTipo("Hospital")).thenReturn(List.of(entity));
        when(mapper.toSimpleDtoList(List.of(entity))).thenReturn(List.of(dto));

        List<CentroSaludDto> result = service.listarPorTipo("Hospital");

        assertEquals(1, result.size());
        verify(repository).findByTipo("Hospital");
    }

    @Test
    void testVerificarAprobado() {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));

        boolean result = service.verificarAprobado(1L);

        assertTrue(result);
        verify(repository).findById(1L);
    }

    @Test
    void testVerificarAprobado_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.verificarAprobado(1L));
    }

    @Test
    void testActualizarNombre() {
        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toSimpleDto(entity)).thenReturn(dto);

        CentroSaludDto result = service.actualizarNombre(1L, "Nuevo Nombre");

        assertEquals("Hospital Lima", result.getNombre());
        verify(repository).findById(1L);
        verify(repository).save(entity);
    }

    @Test
    void testActualizarNombre_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.actualizarNombre(1L, "Nuevo Nombre"));
    }
}
