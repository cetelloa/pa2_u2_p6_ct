package com.uce.edu.ec;

import java.time.LocalDateTime;

import com.uce.edu.ec.application.service.CiudadanoService;
import com.uce.edu.ec.application.service.EmpleadoService;
import com.uce.edu.ec.application.service.EstudianteService;
import com.uce.edu.ec.domain.model.Ciudadano;
import com.uce.edu.ec.domain.model.Empleado;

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
        private EmpleadoService empleadoService;

        @Inject
        private CiudadanoService ciudadanoService;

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
            // System.out.println(
            // "ID: " + est.getId() + ", Nombre: " + est.getNombre() + ", Apellido: " +
            // est.getApellido()
            // + ", Genero: " + est.getGenero());
            // });

            // System.out.println("#################################");

            // this.estudianteService.seleccionarPorGeneroTyped("Femenino").forEach(est -> {
            // System.out.println(
            // "ID: " + est.getId() + ", Nombre: " + est.getNombre() + ", Apellido: " +
            // est.getApellido()
            // + ", Genero: " + est.getGenero());
            // });

            // System.out.println("#################################");
            // this.estudianteService.seleccionarPorRangoFecha(LocalDate.of(1990, 1, 1),
            // LocalDate.of(2000, 12, 31))
            // .forEach(est -> {
            // System.out.println(
            // "ID: " + est.getId() + ", Nombre: " + est.getNombre() + ", Apellido: "
            // + est.getApellido()
            // + ", Fecha Nacimiento: " + est.getFechaNacimiento());
            // });

            // System.out.println("#################################");
            // System.out.println("Contar estudiantes: " + this.estudianteService.contar());

            // System.out.println("#################################");

            // this.estudianteService.seleccionarTodosNative().forEach(System.out::println);

            // this.estudianteService.seleccionarTodosCriteria().forEach(System.out::println);

            // System.out.println("#################################");
            // this.estudianteService.seleccionarPorNombreCriteria("Carlos").forEach(System.out::println);

            // System.out.println("#################################");
            // this.estudianteService.seleccionarDinamicoCriteria("Carlos",
            // "Perez").forEach(System.out::println);
            // System.out.println("#################################");
            // this.estudianteService.seleccionarDinamicoCriteria(null,
            // "Perez").forEach(System.out::println);
            // System.out.println("#################################");
            // this.estudianteService.seleccionarDinamicoCriteria("Carlos",
            // null).forEach(System.out::println);
            // System.out.println("#################################");
            // this.estudianteService.seleccionarDinamicoCriteria(null,
            // null).forEach(System.out::println);

            // Ciudadano ciudadano = new Ciudadano();
            // // ciudadano.setNombre("Maria");
            // // ciudadano.setFechaNacimiento(LocalDateTime.now().minusYears(30));

            // this.ciudadanoService.crearCiudadano(ciudadano);

            // Empleado empleado = new Empleado();
            // empleado.setSalario(500.00);
            // empleado.setFechaIngreso(LocalDateTime.now());

            // this.empleadoService.crearCiudadano(empleado);

            /* /////////////// */

            // Ciudadano ciudadano = new Ciudadano();
            // ciudadano.setFechaNacimiento(LocalDateTime.now().minusYears(30));
            // ciudadano.setNombre("Maria");

            // Empleado empleado1 = new Empleado();
            // empleado1.setSalario(500.00);
            // empleado1.setFechaIngreso(LocalDateTime.now());
            // empleado1.setCiudadano(ciudadano);

            // this.empleadoService.crearCiudadano(empleado1);

            // Ciudadano ciudadano = new Ciudadano();
            // ciudadano.setFechaNacimiento(LocalDateTime.now().minusYears(30));
            // ciudadano.setNombre("Jenifer Obando");
            // this.ciudadanoService.crearCiudadano(ciudadano);

            // ciudadano.setNombre("Jenifer Obando26");

            // System.out.println(ciudadano.getId());

            Ciudadano ciudadano = new Ciudadano();
            ciudadano.setFechaNacimiento(LocalDateTime.now().minusYears(30));
            ciudadano.setNombre("Nuevo ciudadano");

            Empleado empleado1 = new Empleado();
            empleado1.setSalario(10000.00);
            empleado1.setFechaIngreso(LocalDateTime.now());
            empleado1.setCiudadano(ciudadano);
            this.empleadoService.crearEmpleado(empleado1);

            return 0;

        }
    }

}
