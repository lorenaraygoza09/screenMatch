package com.aluraCursos.screenMatch.controller;


import com.aluraCursos.screenMatch.dto.EpisodioDTO;
import com.aluraCursos.screenMatch.dto.SerieDTO;
import com.aluraCursos.screenMatch.model.Episodio;
import com.aluraCursos.screenMatch.repository.SerieRepository;
import com.aluraCursos.screenMatch.service.SerieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

//indicando modelo MVC
@RestController
@RequestMapping("/series")
public class SerieController {

    @Autowired
    private SerieService servicio;


    //mapeando un endpoint
    @GetMapping()
    public List<SerieDTO> obtenerTodasLasSeries() {
        return servicio.obtenerTodasLasSeries();
    }

    @GetMapping("/top5")
    public List<SerieDTO> obtenerTop5() {
        return servicio.obtenerTop5();
    }

    @GetMapping("/lanzamientos")
    public List<SerieDTO> obtenerLanzamientosRecientes() {
        return servicio.obtenerLanzamientosMasRecientes();
    }

    //lo que va dentro de las llaves indica que es dinamico o que ya forma parte del codigo
    @GetMapping("/{id}")
    public SerieDTO obtenerPorId(@PathVariable Long id) {
        return servicio.obtenerPorId(id);
    }


    @GetMapping("/{id}/temporadas/todas")
    public List<EpisodioDTO> obtenerTodasLasTemporadas(@PathVariable Long id) {
        return servicio.obtenerTodasLasTemporadas(id);
    }

    @GetMapping("/{id}/temporadas/{numTemporada}")
    public List<EpisodioDTO> obtenerTemporadasPorNumero(@PathVariable Long id, @PathVariable Long numTemporada){
        return servicio.obtenerTemporadasPorNumero(id, numTemporada);
    }

    @GetMapping("/categoria/{nombreGenero}")
    public List<SerieDTO> obtenerSeriesPorCategoria(@PathVariable String nombreGenero){
        return servicio.obtenerSeriesPorGenero(nombreGenero);
    }
}
