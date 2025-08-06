package com.aluraCursos.screenMatch.model;

import jakarta.persistence.*;

import java.time.DateTimeException;
import java.time.LocalDate;
@Entity
@Table(name = "episodios")
public class Episodio {
    //anotacion para marcar el atributo como id
    @Id
    //anotacion para que el id se genere en automatico
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Integer temporada;
    private String titulo;
    private Integer numEpisodio;
    private Double evaluacion;
    private LocalDate fechaDeLanzamiento;
    @ManyToOne
    private Serie serie;
//constructor predeterminado
    public Episodio(){}
    public Episodio(Integer numTemporada, DatosEpisodio d){
        this.temporada = numTemporada;
        this.titulo = d.titulo();
        this.numEpisodio = d.numEpisodio();
        try {
            this.evaluacion = Double.valueOf(d.evaluacion());
        } catch (NumberFormatException e){
            this.evaluacion = 0.0;
        }
        //validacion de fecha
        try{
            this.fechaDeLanzamiento = LocalDate.parse(d.fechaDeLanzamiento());
            } catch (DateTimeException e){
                this.fechaDeLanzamiento = null;
            }
    }
    public Integer getTemporada() {
        return temporada;
    }

    public void setTemporada(Integer temporada) {
        this.temporada = temporada;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getNumEpisodio() {
        return numEpisodio;
    }

    public void setNumEpisodio(Integer numEpisodio) {
        this.numEpisodio = numEpisodio;
    }

    public Double getEvaluacion() {
        return evaluacion;
    }

    public void setEvaluacion(Double evaluacion) {
        this.evaluacion = evaluacion;
    }

    public LocalDate getFechaDeLanzamiento() {
        return fechaDeLanzamiento;
    }

    public void setFechaDeLanzamiento(LocalDate fechaDeLanzamiento) {
        this.fechaDeLanzamiento = fechaDeLanzamiento;
    }

    public Serie getSerie() {
        return serie;
    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }

    @Override
    public String toString() {
        return "temporada: " + temporada +
                ", titulo: '" + titulo + '\'' +
                ", numero de episodio: " + numEpisodio +
                ", evaluacion: " + evaluacion +
                ", fecha de estreno: " + fechaDeLanzamiento;
    }
}
