package com.aluraCursos.screenMatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

//ignora los demas datos que la api contiene, solo nos da los
//que indicamos
@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosSerie(
        //JsonAlias solo permite leer
        @JsonAlias("Title") String titulo,
        @JsonAlias("totalSeasons") Integer totalTemporadas,
        @JsonAlias("imdbRating") String evaluacion,
        @JsonAlias("Genre") String genero,
        @JsonAlias ("Actors") String actores,
        @JsonAlias ("Poster") String poster,
        @JsonAlias ("Plot") String sinopsis

        //JsonProperty permite enviar informacion a la API
        //@JsonProperty()
) {
}
