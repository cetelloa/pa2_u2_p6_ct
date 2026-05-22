package com.uce.edu.ec;

import com.uce.edu.ec.application.service.ProfesorService;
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
        private ProfesorService profesorService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Coneccion a base de datos Postgres!!!");

            // Profesor profesor = new Profesor();
            // profesor.setNombre("Grabiela");
            // profesor.setApellido("Rodriguez");
            // profesor.setEspecialidad("Anatomia");
            // profesor.setCorreo("grabielarodriguez@uce.edu.ec");
            // profesor.setGenero("Femenino");

            // this.profesorService.guardar(profesor);

            // System.out.println(this.profesorService.buscar(1).getNombre());

            // Profesor profe = this.profesorService.buscar(1);
            // profe.setCorreo("cambiocorre@");
            // this.profesorService.actualizar(profe);

            this.profesorService.eliminar(2);

            return 0;
        }
    }

}
