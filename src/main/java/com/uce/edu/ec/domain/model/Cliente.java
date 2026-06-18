package com.uce.edu.ec.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @SequenceGenerator(name = "seq_cliente_generador", sequenceName = "seq_cliente", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cliente_generador")
    @Column(name = "clie_id")
    private Integer id;
    @Column(name = "clie_cedula")
    private String cedula;
    @Column(name = "clie_nombre")
    private String nombre;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL) // uno a muchos con pedidos ojo el nombre debe ser excto
                                                                // hace referencia a la
    // otra clase
    private List<Pedido> pedidos;

    // public Integer getId() {
    // return id;
    // }

    // public void setId(Integer id) {
    // this.id = id;
    // }

    // public String getCedula() {
    // return cedula;
    // }

    // public void setCedula(String cedula) {
    // this.cedula = cedula;
    // }

    // public String getNombre() {
    // return nombre;
    // }

    // public void setNombre(String nombre) {
    // this.nombre = nombre;
    // }

}
