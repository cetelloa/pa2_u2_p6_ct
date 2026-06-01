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

            // this.profesorService.buscarTodos().forEach(prof -> {
            //     System.out.println(
            //             "ID: " + prof.getId() + ", Nombre: " + prof.getNombre() + ", Apellido: " + prof.getApellido()
            //                     + ", Especialidad: " + prof.getEspecialidad() + ", Materia: " + prof.getMateria()
            //                     + ", Email: " + prof.getEmail());
            // });

            // Profesor prof = this.profesorService.buscarPorId(3);
            // prof.setSalario(300.00);
            // this.profesorService.actualizar(prof);

            // System.out.println("BUSQUEDA POR SALARIO");
            
            // System.out.println(this.profesorService.buscarPorSalario(300));

            // this.profesorService.buscarPorIniciales("Je").forEach(prof2 -> {
            //     System.out.println(
            //             "ID: " + prof2.getId() + ", Nombre: " + prof2.getNombre() + ", Apellido: " + prof2.getApellido()
            //                     + ", Especialidad: " + prof2.getEspecialidad() + ", Materia: " + prof2.getMateria()
            //                     + ", Email: " + prof2.getEmail());
            // });
            this.profesorService.seleccionarPorGenero("Masculino").forEach(prof3 -> {
                System.out.println(
                        "ID: " + prof3.getId() + ", Nombre: " + prof3.getNombre() + ", Apellido: " + prof3.getApellido()
                                + ", Especialidad: " + prof3.getEspecialidad() + ", Materia: " + prof3.getMateria()
                                + ", Email: " + prof3.getEmail());
            });

            this.profesorService.seleccionarPorGeneroTyped("Femenino").forEach(prof3 -> {
                System.out.println(
                        "ID: " + prof3.getId() + ", Nombre: " + prof3.getNombre() + ", Apellido: " + prof3.getApellido()
                                + ", Especialidad: " + prof3.getEspecialidad() + ", Materia: " + prof3.getMateria()
                                + ", Email: " + prof3.getEmail());
            });

            this.profesorService.seleccionarPorRangoFecha(java.time.LocalDate.of(1980, 1, 1),
                    java.time.LocalDate.of(1990, 12, 31)).forEach(prof4 -> {
                        System.out.println(
                                "ID: " + prof4.getId() + ", Nombre: " + prof4.getNombre() + ", Apellido: " + prof4.getApellido()
                                        + ", Especialidad: " + prof4.getEspecialidad() + ", Materia: " + prof4.getMateria()
                                        + ", Email: " + prof4.getEmail());
                    });

                   System.out.println("Total de profesores: " + this.profesorService.seleccionarContar());



            return 0;
        }
    }

}
