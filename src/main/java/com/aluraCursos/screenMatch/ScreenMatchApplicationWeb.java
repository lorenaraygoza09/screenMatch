package com.aluraCursos.screenMatch;

import com.aluraCursos.screenMatch.Principal.Principal;
import com.aluraCursos.screenMatch.repository.SerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenMatchApplicationWeb implements CommandLineRunner {
//indica la inyeccion de dependencias
	@Autowired
	private SerieRepository repository;
	public static void main(String[] args) {

		SpringApplication.run(ScreenMatchApplicationWeb.class, args);
	}
	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(repository);
		principal.mostrarMenu();
	}
}
