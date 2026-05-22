package com.uce.edu.ec;

import com.uce.edu.ec.application.service.EstudianteService;
import com.uce.edu.ec.application.service.ProfesorService;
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

            System.out.println("=== Conexión a base de datos Postgres ===");

            // Profesor profesor = new Profesor();
            // profesor.setNombre("Esteban");
            // profesor.setApellido("Alvarez");
            // profesor.setGenero("Maculino");
            // profesor.setEspecialidad("Filosofia");

            // this.profesorService.guardar(profesor);

            // Profesor profesor1 = this.profesorService.buscar(1);
            // if (profesor1 != null) {
            // System.out.println("Profesor encontrado: " + profesor1.getNombre() + " " +
            // profesor1.getApellido()
            // + " | Especialidad: " + profesor1.getEspecialidad()
            // + " | Correo: " + profesor1.getCorreo());
            // } else {
            // System.out.println("Profesor con ID 1 no encontrado.");
            // }

            // Profesor profe1 = this.profesorService.buscar(1);
            // profe1.setCorreo("Aqui va el cambio");
            // this.profesorService.actualizar(profe1);

            this.profesorService.eliminar(1);
            return 0;
        }
    }

}
