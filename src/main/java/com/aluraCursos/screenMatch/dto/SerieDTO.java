package com.aluraCursos.screenMatch.dto;

import com.aluraCursos.screenMatch.model.Categoria;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public record SerieDTO(
        Long id,
       String titulo,
       Integer totalTemporadas,
       Double evaluacion,
       Categoria genero,
       String actores,
       String poster,
       String sinopsis
) {
}
