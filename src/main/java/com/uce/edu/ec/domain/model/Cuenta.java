package com.uce.edu.ec.domain.model;

import java.util.List;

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
import lombok.ToString;

@Getter
@Setter
@ToString(exclude = { "tranferenciaOrigen", "tranferenciaDestino" })
@Entity
@Table(name = "cuenta")
public class Cuenta {

    @Id
    @SequenceGenerator(name = "seq_cuenta_generador", sequenceName = "seq_cuenta", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cuenta_generador")
    @Column(name = "cuen_id")
    private Integer id;

    @Column(name = "cuen_numero_cuenta")
    private String numeroCuenta;

    @Column(name = "cuen_saldo")
    private Double saldo;

    @OneToMany(mappedBy = "cuentaOrigen")
    private List<Transferencia> tranferenciaOrigen;

    @OneToMany(mappedBy = "cuentaDestino")
    private List<Transferencia> tranferenciaDestino;

}
