package com.uce.edu.ec.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "estudiante") // se mapea sobre la tabla estudiante
public class Estudiante {

    @SequenceGenerator(name = "seq_estudiante_generador", sequenceName = "seq_estudiante", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_estudiante_generador")
    @Column(name = "estu_id")
    @Id
    private Integer id;
    @Column(name = "estu_cedula", unique=true)
    private String cedula;
    @Column(name = "estu_nombre")
    private String nombre;
    @Column(name = "estu_apellido")
    private String apellido;
    @Column(name = "estu_fecha_nacimiento")
    private LocalDate fechaNacimiento;
    @Column(name = "estu_genero")
    private String genero;

    // Relación One-to-One inversa: Un estudiante tiene un profesor tutor
    @OneToOne(mappedBy = "estudianteAsignado")
    private Profesor profesorTutor;

    @Override
    public String toString() {
        return "Estudiante [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido + ", fechaNacimiento="
                + fechaNacimiento + ", genero=" + genero + ", cedula=" + cedula+"]";
    }

}
