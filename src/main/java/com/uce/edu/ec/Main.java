package com.uce.edu.ec;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.uce.edu.ec.application.service.ClienteService;
import com.uce.edu.ec.domain.model.Cliente;
import com.uce.edu.ec.domain.model.Pedido;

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
        private ClienteService clienteService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Coneccion a base de datos Postgres!!!");

            Cliente cliente = new Cliente();
            cliente.setCedula("1234567890");
            cliente.setNombre("Carlos Esteban");

            Pedido pedido = new Pedido();
            pedido.setTotal(150.00);
            pedido.setFecha(LocalDate.of(2026, 10, 10));
            pedido.setCliente(cliente);

            Pedido pedido1 = new Pedido();
            pedido1.setTotal(150.00);
            pedido1.setFecha(LocalDate.of(2026, 9, 25));
            pedido1.setCliente(cliente);

            Pedido pedido2 = new Pedido();
            pedido2.setTotal(150.00);
            pedido2.setFecha(LocalDate.of(2026, 9, 25));
            pedido2.setCliente(cliente);

            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(pedido);
            pedidos.add(pedido1);
            pedidos.add(pedido2);
            cliente.setPedidos(pedidos);

            this.clienteService.guardarCliente(cliente);

            return 0;

        }
    }

}
