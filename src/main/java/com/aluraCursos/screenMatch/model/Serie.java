package com.aluraCursos.screenMatch.model;
//import com.aluraCursos.screenMatch.service.ConsultaChatGpt;
import jakarta.persistence.*;
import java.util.List;
import java.util.OptionalDouble;
//marcando esta clase como tabla en la db
@Entity
//cambiar el nombre de la tabla
@Table(name = "series")
public class Serie {
    //anotacion para marcar el atributo como id
    @Id
    //anotacion para que el id se genere en automatico
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    //definir que cada entrada sea unica
    @Column(unique = true)
    private String titulo;
    private Integer totalTemporadas;
    private Double evaluacion;
    //declarando que estamos trabajando con ENUMS
    @Enumerated(EnumType.STRING)
    private Categoria genero;
    private String actores;
    private String poster;
    private String sinopsis;


    //cascade, hace algo despues de que se actualiza
    @OneToMany(mappedBy = "serie", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Episodio> episodios;


    //constructor predeterminado requerido por JPA
    public Serie(){}
    public Serie(DatosSerie datosSerie){
        this.titulo = datosSerie.titulo();
        this.totalTemporadas = datosSerie.totalTemporadas();
        this.evaluacion = OptionalDouble.of(Double.valueOf(datosSerie.evaluacion())).orElse(0);
        this.genero = Categoria.fromString(datosSerie.genero().split(",")[0].trim());//recortando el valor al primer indice en caso de tener mas de 1 genero
        this.actores = datosSerie.actores();
        this.poster = datosSerie.poster();
        this.sinopsis = datosSerie.sinopsis();
        //this.sinopsis = ConsultaChatGpt.obtenerTraduccion(datosSerie.sinopsis());

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getTotalTemporadas() {
        return totalTemporadas;
    }

    public void setTotalTemporadas(Integer totalTemporadas) {
        this.totalTemporadas = totalTemporadas;
    }

    public Double getEvaluacion() {
        return evaluacion;
    }

    public void setEvaluacion(Double evaluacion) {
        this.evaluacion = evaluacion;
    }

    public Categoria getGenero() {
        return genero;
    }

    public void setGenero(Categoria genero) {
        this.genero = genero;
    }

    public String getActores() {
        return actores;
    }

    public void setActores(String actores) {
        this.actores = actores;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public List<Episodio> getEpisodios() {
        return episodios;
    }

    public void setEpisodios(List<Episodio> episodios) {
        episodios.forEach(e -> e.setSerie(this));
        this.episodios = episodios;
    }

    @Override
    public String toString() {
        return "Genero: " + genero +
                ", Titulo: '" + titulo + '\'' +
                ", Temporadas: " + totalTemporadas +
                ", Evaluacion: " + evaluacion +
                ", Actores: '" + actores + '\'' +
                ", Poster: '" + poster + '\'' +
                ", Sinopsis:'" + sinopsis + '\'' +
                ", Episodios:'" + episodios + '\'';
    }
}
