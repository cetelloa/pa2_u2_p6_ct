package com.uce.edu.ec;

import com.uce.edu.ec.application.service.EstudianteService;
import com.uce.edu.ec.application.service.ProfesorService;
import com.uce.edu.ec.domain.model.Estudiante;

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

            // Profesor profesor = new Profesor();
            // profesor.setNombre("Juan");
            // profesor.setApellido("Pérez");
            // profesor.setEmail("ceecthct");
            // profesor.setEspecialidad("Matemáticas");
            // profesor.setMateria("Álgebra");
            // profesor.setSalario(1500.00);

            
            // this.profesorService.guardar(profesor);
            
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("María");
            estudiante.setApellido("Gómez");
            estudiante.setCedula("1234567890");
            estudiante.setFechaNacimiento(java.time.LocalDate.of(2000, 5, 15));
            estudiante.setGenero("Femenino");
    

            this.estudianteService.guardar(estudiante);
            
            
            
            return 0;
        
        }
    }
}


