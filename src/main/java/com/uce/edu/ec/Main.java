package com.uce.edu.ec;

import com.uce.edu.ec.application.service.EstudianteService;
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
        private ProfesorService profesorService;
        
        @Inject
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) throws Exception {

            Estudiante estudiante = new Estudiante();
            estudiante.setCedula("1234567890");
            estudiante.setNombre("Juan");
            estudiante.setApellido("Pérez");
            estudiante.setFechaNacimiento(java.time.LocalDate.of(2000, 1, 1));
            estudiante.setGenero("Masculino");


            Profesor profesor = new Profesor();
            profesor.setNombre("María");
            profesor.setApellido("González");
            profesor.setEmail("cetelloa@uce.edu.ec");
            profesor.setEspecialidad("Matemáticas");
            profesor.setMateria("Álgebra");
            profesor.setSalario(2500.0);
            profesor.setGenero("Femenino");
            profesor.setEstudianteAsignado(estudiante);

            this.profesorService.guardar(profesor);


            
            
            
            
            return 0;
        
        }
    }
}


