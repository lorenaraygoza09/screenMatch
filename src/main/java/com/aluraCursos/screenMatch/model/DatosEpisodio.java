package com.aluraCursos.screenMatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//ignorando los datos no solicitados
@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosEpisodio(
        //solicitando datos y acoplando sus nombres
        @JsonAlias("Title") String titulo,
        @JsonAlias("Episode") Integer numEpisodio,
        @JsonAlias("imdbRating") String evaluacion,
        @JsonAlias("Released") String fechaDeLanzamiento
) {
}
