package com.aluraCursos.screenMatch.repository;

import com.aluraCursos.screenMatch.dto.EpisodioDTO;
import com.aluraCursos.screenMatch.model.Categoria;
import com.aluraCursos.screenMatch.model.Episodio;
import com.aluraCursos.screenMatch.model.Serie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

//long es el tipo de dato del id
public interface SerieRepository extends JpaRepository<Serie, Long> {
    //optional pq puede o no haber coincidencias entre el titulo del usuario y los de la db
    Optional<Serie> findByTituloContainsIgnoreCase(String nombreSerie);

    //encontrar los 5 capitulos mejor evaluados en orden descendente
    List<Serie> findTop5ByOrderByEvaluacionDesc();

    //encontrar series por el genero/categoria
    List<Serie> findByGenero(Categoria categoria);

    //encontrar series por numero de temporadas y evaluacion
    //List<Serie> findByTotalTemporadasLessThanEqualAndEvaluacionGreaterThanEqual(int totalTemporadas, double evaluacion);

    //ejecutando una query con lenguaje de sql nativo
    //SIN MODIFICAR, es algo estatico ya que no se puede estar cambiando mientras interactuas con el programa
    //@Query("SELECT * FROM series WHERE series.total_temporadas <= 3 AND series.evaluacion >= 7.5")
    //MODIFICADA PARA QUE SEA DINAMICA
    // : indican que estamos hablando del atributo del constructor y no de la variable declarada en la tabla de Serie
    @Query("SELECT s FROM Serie s WHERE s.totalTemporadas <= :totalTemporadas AND s.evaluacion >= :evaluacion")
    List<Serie> seriesPorTemporadaYEvaluacion(int totalTemporadas, double evaluacion);

    //buscando episodios por titulo
    //JOIN indica relacion entre 2 tablas (Serie, Episodio)
    //ILIKE se usa como ignoreCase()
    @Query("SELECT e FROM Serie s JOIN s.episodios e WHERE e.titulo ILIKE %:nombreEpisodio%")
    List<Episodio> episodiosPorNombre(String nombreEpisodio);

    // buscando mejores episodios por serie
    @Query("SELECT e FROM Serie s JOIN s.episodios e WHERE s = :serie ORDER BY e.evaluacion DESC LIMIT 5")
    List<Episodio> top5EpisodiosPorSerieDesc(Serie serie);

    @Query("SELECT s FROM Serie s " + "JOIN s.episodios e " + "GROUP BY s " + "ORDER BY MAX(e.fechaDeLanzamiento) DESC LIMIT 5")
    List<Serie> lanzamientosRecientes();

    @Query("SELECT e FROM Serie s JOIN s.episodios e WHERE s.id = :id AND e.temporada = :numTemporada")
    List<Episodio> obtenerTemporadasPorNumero(Long id, Long numTemporada);
}
