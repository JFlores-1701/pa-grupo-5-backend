package com.upc.pa_grupo_cinco_backend.mapper;

import com.upc.pa_grupo_cinco_backend.dto.CentroSaludCalifDto;
import com.upc.pa_grupo_cinco_backend.dto.CentroSaludDto;
import com.upc.pa_grupo_cinco_backend.entity.CentroSaludEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CentroSaludMapper {

    CentroSaludEntity toEntity(CentroSaludDto dto);

    @Named("simple")
    CentroSaludDto toSimpleDto(CentroSaludEntity entity);

    @IterableMapping(qualifiedByName = "simple")
    List<CentroSaludDto> toSimpleDtoList(List<CentroSaludEntity> entities);

    @Named("complete")
    @Mapping(target = "calificacion", expression = "java(entity.calcularCalificacion())")
    @Mapping(target = "aprobado", expression = "java(entity.estaAprobado())")
    CentroSaludCalifDto toCompleteDto(CentroSaludEntity entity);

    @IterableMapping(qualifiedByName = "complete")
    List<CentroSaludCalifDto> toCompleteDtoList(List<CentroSaludEntity> entities);
}
