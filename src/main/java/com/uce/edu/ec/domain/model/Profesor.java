package com.uce.edu.ec.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
@Table(name = "profesor")
@NamedQueries({@NamedQuery(name = "Profesor.buscarPorGenero", query = "SELECT p FROM Profesor p WHERE p.genero = :genero"),
@NamedQuery(name = "Profesor.buscarPorApellido", query = "SELECT p FROM Profesor p WHERE p.apellido = :apellido"),
@NamedQuery(name = "Profesor.buscarPorRangoFecha", query = "SELECT p FROM Profesor p WHERE p.fechaNacimiento BETWEEN :inicio AND :fin"),
@NamedQuery(name = "Profesor.contar", query = "SELECT COUNT(p) FROM Profesor p")
})
public class Profesor {

    @SequenceGenerator(name = "seq_profesor_generador", sequenceName = "seq_profesor", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_profesor_generador")

    @Id
    @Column(name = "prof_id")
    private Integer id;

    @Column(name = "prof_nombre")
    private String nombre;
    @Column(name = "prof_apellido")
    private String apellido;
    @Column(name = "prof_email")
    private String email;
    @Column(name = "prof_especialidad")
    private String especialidad;
    @Column(name = "prof_materia")
    private String materia;
    @Column(name = "prof_salario")
    private Double salario;
    @Column(name = "prof_genero")
    private String genero;
    @Column(name = "prof_fecha_nacimiento")
    private LocalDate fechaNacimiento;

    // Relación One-to-One: Un profesor puede ser asignado a un estudiante
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "prof_estudiante_asignado")
    private Estudiante estudianteAsignado;

}
