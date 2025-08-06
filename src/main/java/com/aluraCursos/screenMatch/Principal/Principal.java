package com.aluraCursos.screenMatch.Principal;

import com.aluraCursos.screenMatch.model.*;
import com.aluraCursos.screenMatch.repository.SerieRepository;
import com.aluraCursos.screenMatch.service.ConsumoApi;
import com.aluraCursos.screenMatch.service.ConvierteDatos;
import org.antlr.v4.runtime.atn.EpsilonTransition;

import java.util.*;
import java.util.stream.Collectors;

public class Principal {

    //ATRIBUTOS
    private Scanner scanner = new Scanner(System.in);
    private ConsumoApi consumoApi = new ConsumoApi();
    private final String URL_BASE = "http://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=d5ccd619";
    private ConvierteDatos conversor = new ConvierteDatos();
    private List<DatosSerie> datosSeries = new ArrayList<>();
    private SerieRepository repositorio;

    private List<Serie> series;
    private Optional<Serie> serieBuscada;

    public Principal(SerieRepository repository) {
        this.repositorio = repository;
    }


    public void mostrarMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    Ingresa la opcion deseada:
                    1 - Buscar series
                    2 - Buscar episodios
                    3 - Mostrar series buscadas
                    4 - Buscar series por titulo
                    5 - Top 5 series
                    6 - Buscar serie por genero
                    7 - Filtrar series por temporadas y evaluación
                    8 - Buscar episdios por titulo
                    9 - Top 5 mejores episodios por serie
                    
                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    buscarSerieWeb();
                    break;

                case 2:
                    buscarEpisodioPorSerie();
                    break;

                case 3:
                    mostrarSeriesBuscadas();
                    break;

                case 4:
                    buscarSeriesPorTitulo();
                    break;

                case 5:
                    buscarTop5Series();
                    break;

                case 6:
                    buscarSeriePorGenero();
                    break;

                case 7:
                    filtrarSeriesPorTemporadaYEvaluacion();
                    break;

                case 8:
                    buscarEpisodiosPorTitulo();
                    break;

                case 9:
                    top5EpisodiosPorSerieDesc();
                    break;

                case 0:
                    System.out.println("Cerrando aplicación...");
                    break;

                default:
                    System.out.println("Ingresa una opción válida");
            }
        }
    }


    private DatosSerie getDatosSerie() {
            System.out.println("Escribe el nombre de la serie deseada");
            var nombreSerie = scanner.nextLine();
            var json = consumoApi.obtenerDatos(URL_BASE + nombreSerie.replace(" ", "+") + API_KEY);
            System.out.println(json);
            DatosSerie datos = conversor.obtenerDatos(json, DatosSerie.class);
            return datos;
        }

        private void buscarEpisodioPorSerie() {
            mostrarSeriesBuscadas();
            System.out.println("Escribe el nombre de la serie de la cual deseas ver los episodios");
            var nombreSerie = scanner.nextLine();

            Optional<Serie> serie = series.stream()
                    .filter(s -> s.getTitulo().toLowerCase().contains(nombreSerie.toLowerCase()))
                    .findFirst();

            if (serie.isPresent()){
                var serieEncontrada = serie.get();
                List<DatosTemporadas> temporadas = new ArrayList<>();

                for (int i = 1; i <= serieEncontrada.getTotalTemporadas(); i++) {
                    var json = consumoApi.obtenerDatos(URL_BASE + serieEncontrada.getTitulo().replace(" ", "+") + "&Season=" + i + API_KEY);
                    DatosTemporadas datosTemporadas = conversor.obtenerDatos(json, DatosTemporadas.class);
                    datosTemporadas.numTemporada(i);
                    temporadas.add(datosTemporadas);
                }
                temporadas.forEach(System.out::println);

                List<Episodio> episodios = temporadas.stream()
                        .flatMap(d -> d.episodios().stream()
                                .map(e -> {
                                    Episodio episodio = new Episodio(d.numTemporada(), e);
                                    episodio.setSerie(serieEncontrada); // Asocia cada episodio con la serie
                                    return episodio;
                                }))
                        .collect(Collectors.toList());
                serieEncontrada.setEpisodios(episodios);
                repositorio.save(serieEncontrada);
                System.out.println("Episodio encontrado.");
            } else {
                System.out.println("Episodio no encontrado.");
            }
        }

    private void buscarSerieWeb() {
        DatosSerie datos = getDatosSerie();
        Serie serie = new Serie(datos);
        //guardando los datos en la db
        repositorio.save(serie);
        System.out.println(datos);

    }

    private void mostrarSeriesBuscadas() {
        series = repositorio.findAll();
        series.stream()
                .sorted(Comparator.comparing(Serie::getGenero))
                .forEach(System.out::println);
    }

    private void buscarSeriesPorTitulo(){
        System.out.println("Escribe el titulo de la serie que deseas buscar");
        var nombreSerie = scanner.nextLine();
        this.serieBuscada = repositorio.findByTituloContainsIgnoreCase(nombreSerie);
        if (serieBuscada.isPresent()){
            System.out.println("La serie buscada es: " + serieBuscada.get());
        } else {
            System.out.println("La serie no fue encontrada");
        }
    }

    private void buscarTop5Series() {
    List<Serie> topSeries = repositorio.findTop5ByOrderByEvaluacionDesc();
    topSeries.forEach(s ->
            System.out.println("Serie: " + s.getTitulo() + " Evaluación: " + s.getEvaluacion()));
    }

    private void buscarSeriePorGenero(){
        System.out.println("Ingresa el genero/categoria de la serie que deseas buscar");
        var generoUsuario = scanner.nextLine();
        var categoria = Categoria.fromEspanol(generoUsuario);
        List<Serie> seriesPorGenero = repositorio.findByGenero(categoria);
        System.out.println("Series de la categoria " + generoUsuario);
        seriesPorGenero.forEach(System.out::println);
    }

    private void filtrarSeriesPorTemporadaYEvaluacion(){
        System.out.println("Ingresa la máxima cantidad de temporadas que deseas");
        var totalTemporadas = scanner.nextInt();
        //doble por si arroja algun error
        scanner.nextLine();
        System.out.println("¿Desde que puntuación deseas la serie?");
        var evaluacion = scanner.nextDouble();
        List<Serie> filtroSeries = repositorio.seriesPorTemporadaYEvaluacion(totalTemporadas, evaluacion);
        System.out.println("***** SERIES FILTRADAS *****");
        filtroSeries.forEach( s ->
                System.out.println("Serie: " + s.getTitulo() + " - Evaluación: " + s.getEvaluacion() + " - Total de temporadas: " + s.getTotalTemporadas()));
    }

    private void buscarEpisodiosPorTitulo(){
        System.out.println("Ingresa el nombre del episodio deseado");
        var nombreEpisodio = scanner.nextLine();
        List<Episodio> episodioEncontrado = repositorio.episodiosPorNombre(nombreEpisodio);
        episodioEncontrado.forEach( e ->
                System.out.printf("Serie: %s | Episodio %s | Temporada: %s | Evaluación: %s\n",
                        e.getSerie().getTitulo(), e.getTitulo(), e.getTemporada(), e.getEvaluacion()));
    }

    private void top5EpisodiosPorSerieDesc(){
        buscarSeriesPorTitulo();
        if (serieBuscada.isPresent()){
            Serie serie = serieBuscada.get();
            List<Episodio> topEpisodios = repositorio.top5EpisodiosPorSerieDesc(serie);
        topEpisodios.forEach(e ->
                System.out.printf("Serie: %s | Episodio %s | Temporada: %s | Evaluación: %s\n",
                        e.getSerie().getTitulo(), e.getTitulo(), e.getTemporada(), e.getEvaluacion()));
        }
    }

    public List<DatosSerie> getDatosSeries() {
        return datosSeries;
    }

    public void setDatosSeries(List<DatosSerie> datosSeries) {
        this.datosSeries = datosSeries;
    }
}



//EL SIGUIENTE CODIGO FUE REALIZADO PARA APRENDIZAJE, EL CODIGO FINAL
// ES EL DE ARRIBA Y FUE OPTIMIZADO PERO HACEN LO MISMO
    /*
        //mostrar solo el titulo de los episodios cuando se imprimen las temporadas
//        for (int i = 0; i < datos.totalTemporadas(); i++) {
//            //obtener todos los episodios y sus datos
//            List<DatosEpisodio> episodiosTemporada = temporadas.get(i).episodios();
//            for (int j = 0; j < episodiosTemporada.size(); j++) {
//                //imprimir solo el titulo del episodio
//                System.out.println(j + 1 + " " + episodiosTemporada.get(j).titulo());
//            }
//        }

        //lambda
        // t (argumento) -> (ordena lo que hay que hacer)
        //para cada temporada obtendremos el titulo de los episodios, son los ciclos anteriores resumidos en una sola linea
        //temporadas.forEach( t -> t.episodios() ES EL PRIMER CICLO, EXTRAE TODOS LOS EPISODIOS Y LA INFO
        //forEach(e -> System.out.println(e.titulo()))); SEGUNDO CICLO, DE CADA EPISODIO OBTIENE SOLO EL TITULO
        //temporadas.forEach(t -> t.episodios().forEach(e -> System.out.println(e.titulo())));


        //convertir la informacion obtenida en una lista de datosEpisodio
        List<DatosEpisodio> datosEpisodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream())
                //.toList() LISTA INMUTABLE, YA NO SE LE PUEDE AGREGAR NADA DESPUES DE CREARLA
                .collect(Collectors.toList()); //LISTA QUE SI PUEDE RECIBIR CAMBIOS

        //TOP 5 EPISODIOS
        System.out.println("Top 5 episodios mejor evaluados: ");
        datosEpisodios.stream()
                //excluye episodios con evaluacion de NA
                .filter(e -> !e.evaluacion().equals("N/A"))
                .peek(e -> System.out.println("Primer filtro (eliminando N/A) " + e))
                //comparar los datos de evaluacion de mayor a menor
                .sorted(Comparator.comparing(DatosEpisodio::evaluacion).reversed())
                .peek(e -> System.out.println("Segundo ordenación (M>m) " + e))
                .map(e -> e.titulo().toUpperCase())
                .peek(e -> System.out.println("Tercer filtro mayúsculas " + e))
                .limit(5)
                .forEach(System.out::println);

        //convirtiendo los datos a una lista de Episodio
        List<Episodio> episodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream()
                        .map(d -> new Episodio(t.numTemporada(), d)))
                .collect(Collectors.toList());

        //episodios.forEach(System.out::println);


        //busqueda de episodios por fecha de lanzamiento
        System.out.println("Ingresa el año de lanzamiento a partir del cual deseas ver los episodios");
        var fecha = scanner.nextInt();
        scanner.nextLine();
        LocalDate fechaBusqueda = LocalDate.of(fecha, 1, 1);
        //cambiando el formato de fecha por el de mexico, MM months, mm minutes
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        episodios.stream()
                .filter(e -> e.getFechaDeLanzamiento() != null && e.getFechaDeLanzamiento().isAfter(fechaBusqueda))
                .forEach(e -> System.out.println(
                        "Temporada " + e.getTemporada() +
                                " - Episodio " + e.getNumEpisodio() +
                                " - Fecha de estreno " + e.getFechaDeLanzamiento().format(dtf)
                        )
                );



        //BUSCA EPISODIOS POR TITULO O PALABRAS
        System.out.println("Ingresa el titulo del episodio deseado");
        var tituloUsuario = scanner.nextLine();
        Optional<Episodio> episodioBuscado =  episodios.stream()
                .filter(e -> e.getTitulo().toUpperCase().contains(tituloUsuario.toUpperCase()))
                .findFirst();
        if (episodioBuscado.isPresent()){
            System.out.println("Episodio encontrado");
            System.out.println("Datos del episodio: " + episodioBuscado.get());
        } else {
            System.out.println("Episodio no encontrado");
        }


Map<Integer , Double> evaluacionesTemporada = episodios.stream()
        .filter(e -> e.getEvaluacion() > 0.0)
        .collect(Collectors.groupingBy(Episodio::getTemporada,
                Collectors.averagingDouble(Episodio::getEvaluacion)));
        System.out.println(evaluacionesTemporada);
//GENERANDO ESTADISTICAS CON LA CLASE DOUBLESUMMARYSTATISTICS QUE YA CONTIENE ALGUNOS PARAMETROS
        DoubleSummaryStatistics est = episodios.stream()
                .filter(e -> e.getEvaluacion() > 0.0)
                .collect(Collectors.summarizingDouble(Episodio::getEvaluacion));
        System.out.println("Promedio " + est.getAverage());
        System.out.println("Episodio mejor evaluado " + est.getMax());
        System.out.println("Episodio peor evaluado " + est.getMin());
    }
}

     */
