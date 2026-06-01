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

            System.out.println("\n--- TODOS LOS PROFESORES (NativeQuery) ---");
            this.profesorService.seleccionarTodosNative().forEach(System.out::println);

            System.out.println("\n--- PROFESORES POR RANGO SALARIO (BETWEEN) ---");
            this.profesorService.seleccionarPorRangoSalarioNative(1000.0, 3000.0).forEach(System.out::println);

            System.out.println("\n--- PROFESORES POR NOMBRE (LIKE) ---");
            this.profesorService.seleccionarPorNombreLikeNative("J").forEach(System.out::println);

            System.out.println("\n--- PROFESORES ORDENADOS POR SALARIO (ORDER BY DESC) ---");
            this.profesorService.seleccionarTodosOrdenadoSalarioNative().forEach(System.out::println);

            return 0;
        
        }
    }
}


