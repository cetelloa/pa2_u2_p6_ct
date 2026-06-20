package com.uce.edu.ec;

import com.uce.edu.ec.application.service.AlumnoService;
import com.uce.edu.ec.application.service.MateriaService;
import com.uce.edu.ec.domain.model.Alumno;
import com.uce.edu.ec.domain.model.Materia;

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
        private AlumnoService alumnoService;
        @Inject
        private MateriaService materiaService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Coneccion a base de datos Postgres!!!");

            // // Alumno que tomo dos materias
            // Alumno a1 = new Alumno();
            // a1.setNombre("Carlos Esteban");

            // Materia m1 = new Materia();
            // m1.setNombre("P. Avanzada");
            // m1.setNumeroCreditos(4);

            // Materia m2 = new Materia();
            // m2.setNombre("P. Web");
            // m2.setNumeroCreditos(4);

            // List<Materia> materias = new ArrayList<>();
            // materias.add(m1);
            // materias.add(m2);

            // a1.setMaterias(materias);

            // this.alumnoService.crearAlumno(a1);

            // Materia m3 = new Materia();
            // m3.setNombre("P. DATOS");
            // m3.setNumeroCreditos(8);

            // Alumno a2 = new Alumno();
            // a2.setNombre("Maria Fernanda");
            // a2.setMaterias(List.of(m3));
            // Alumno a3 = new Alumno();
            // a3.setNombre("Joel Andrade");
            // a3.setMaterias(List.of(m3));

            // m3.setAlumno(List.of(a2, a3));

            // this.materiaService.crearMateria(m3);

            Materia mat = this.materiaService.buscarMateriaPorId(1);

            mat.getAlumno().forEach(a -> System.out.println(a.getNombre()));

            System.out.println("-----------------------------");

            Alumno alum = this.alumnoService.buscarAlumnoPorId(5);
            alum.getMaterias().forEach(m -> System.out.println(m.getNombre()));

            return 0;

        }
    }

}
