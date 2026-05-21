package com.uce.edu.ec;

import com.uce.edu.ec.application.service.EstudianteService;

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

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Coneccion a base de datos Postgres!!!");

            // Estudiante estudiante = new Estudiante();
            // estudiante.setNombre("Juan");
            // estudiante.setApellido("Perez");
        
            // this.estudianteService.guardar(estudiante); // Guarda primero

            // Ahora actualiza usando su ID
            // Estudiante estudiante1 = this.estudianteService.buscar(2);
            // if (estudiante1 != null) {
            // estudiante1.setGenero("Femenino");
            // this.estudianteService.actualizar(estudiante1);
            // }

            // this.estudianteService.eliminar(3);

            this.estudianteService.buscar(2);
            System.out.println("Estudiante con ID 2: " + this.estudianteService.buscar(2).getNombre());

            return 0;
        }
    }

}
