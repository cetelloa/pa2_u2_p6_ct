package com.uce.edu.ec.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Deprecated
@Table(name = "pedido")
@Entity
public class Pedido {

    @Id
    @SequenceGenerator(name = "seq_pedido_generador", sequenceName = "seq_pedido", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_pedido_generador")
    @Column(name = "pedi_id")
    private Integer id;
    @Column(name = "pedi_total")
    private Double total;
    @Column(name = "pedi_fecha")
    private LocalDate fecha;

    @ManyToOne 
    private Cliente cliente; //Relacion con cliente 

   



}
