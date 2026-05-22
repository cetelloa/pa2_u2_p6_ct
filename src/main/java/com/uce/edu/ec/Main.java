package com.uce.edu.ec;

import java.time.LocalDate;

import org.glassfish.jaxb.core.v2.model.core.ID;

import com.uce.edu.ec.application.service.EstudianteService;
import com.uce.edu.ec.application.service.GenericService;
import com.uce.edu.ec.application.service.ProfesorService;
import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.model.Profesor;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain // Indica que esta clase es el punto de entrada de la aplicación
public class Main {

    public static void main(String[] args) {

        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        @Inject
        private ProfesorService profesorService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Coneccion a base de datos Postgres!!!");

            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Carlos");
            estudiante.setApellido("Tello");
            estudiante.setGenero("Masculino");
            estudiante.setFechaNacimiento(LocalDate.of(2001, 02, 26));

            this.estudianteService.guardar(estudiante);

            Profesor profesor = new Profesor();
            profesor.setNombre("Maria");
            profesor.setApellido("Perez");
            profesor.setGenero("Femenino");
            profesor.setEspecialidad("Programacion");

            this.profesorService.guardar(profesor);

            return 0;
        }
    }

}
