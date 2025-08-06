/* package com.aluraCursos.screenMatch;

import com.aluraCursos.screenMatch.Principal.Principal;
import com.aluraCursos.screenMatch.model.DatosEpisodio;
import com.aluraCursos.screenMatch.model.DatosSerie;
import com.aluraCursos.screenMatch.model.DatosTemporadas;
import com.aluraCursos.screenMatch.repository.SerieRepository;
import com.aluraCursos.screenMatch.service.ConsumoApi;
import com.aluraCursos.screenMatch.service.ConvierteDatos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

//CODIGO COMENTADO PARA QUE NO INTERFIERA EN LA APP WEB
@SpringBootApplication
public class ScreenMatchApplication implements CommandLineRunner {
//indica la inyeccion de dependencias
	@Autowired
	private SerieRepository repository;
	public static void main(String[] args) {
		SpringApplication.run(ScreenMatchApplication.class, args);
	}
	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(repository);
		principal.mostrarMenu();
	}
}


*/


