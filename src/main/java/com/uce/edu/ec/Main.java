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

            // this.estudianteService.buscar(2);
            // System.out.println("Estudiante con ID 2: " +
            // this.estudianteService.buscar(2).getNombre());

            // this.estudianteService.buscarTodos().forEach(est -> {
            // System.out.println(
            // "ID: " + est.getId() + ", Nombre: " + est.getNombre() + ", Apellido: " +
            // est.getApellido());
            // });

            // System.out.println("Imprimir otra forma :");
            // for (var est : this.estudianteService.buscarTodos()) {
            // est.toString();
            // System.out.println(est);
            // }

            // System.out.println("Buscando por nombre 'Carlos':");

            // this.estudianteService.buscarPorNombre("Carlos").forEach(est -> {
            // System.out.println(
            // "ID: " + est.getId() + ", Nombre: " + est.getNombre() + ", Apellido: " +
            // est.getApellido());
            // });

            // System.out.println("#################################");
            // System.out.println("Buscar por cedula: ");
            // System.out.println(this.estudianteService.seleccionarPorCedula("25554225"));

            // Esttudiante est = new Estudiante();

            // this.estudianteService.seleccionarPorGenero("Masculino").forEach(est -> {
            //     System.out.println(
            //             "ID: " + est.getId() + ", Nombre: " + est.getNombre() + ", Apellido: " + est.getApellido()
            //                     + ", Genero: " + est.getGenero());
            // });

            // System.out.println("#################################");

            // this.estudianteService.seleccionarPorGeneroTyped("Femenino").forEach(est -> {
            //     System.out.println(
            //             "ID: " + est.getId() + ", Nombre: " + est.getNombre() + ", Apellido: " + est.getApellido()
            //                     + ", Genero: " + est.getGenero());
            // });

            // System.out.println("#################################");
            // this.estudianteService.seleccionarPorRangoFecha(LocalDate.of(1990, 1, 1), LocalDate.of(2000, 12, 31))
            //         .forEach(est -> {
            //             System.out.println(
            //                     "ID: " + est.getId() + ", Nombre: " + est.getNombre() + ", Apellido: "
            //                             + est.getApellido()
            //                             + ", Fecha Nacimiento: " + est.getFechaNacimiento());
            //         });


            // System.out.println("#################################");
            // System.out.println("Contar estudiantes: " + this.estudianteService.contar());


            // System.out.println("#################################");

            // this.estudianteService.seleccionarTodosNative().forEach(System.out::println);


            // this.estudianteService.seleccionarTodosCriteria().forEach(System.out::println);

            // System.out.println("#################################");
            // this.estudianteService.seleccionarPorNombreCriteria("Carlos").forEach(System.out::println);

            System.out.println("#################################");
            this.estudianteService.seleccionarDinamicoCriteria("Carlos", "Perez").forEach(System.out::println);
            System.out.println("#################################");
            this.estudianteService.seleccionarDinamicoCriteria(null, "Perez").forEach(System.out::println);
            System.out.println("#################################");    
            this.estudianteService.seleccionarDinamicoCriteria("Carlos", null).forEach(System.out::println);
            System.out.println("#################################");
            this.estudianteService.seleccionarDinamicoCriteria(null, null).forEach(System.out::println);
            
        return 0;
        }
    }

}
