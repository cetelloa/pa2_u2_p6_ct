package com.uce.edu.ec;

import java.util.List;

import com.uce.edu.ec.application.service.CuentaService;
import com.uce.edu.ec.application.service.TranferenciaService;
import com.uce.edu.ec.domain.model.Cuenta;
import com.uce.edu.ec.domain.model.Transferencia;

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
        private CuentaService cuentaService;
        @Inject
        private TranferenciaService transferenciaService;

        @Override
        public int run(String... args) throws Exception {

            Cuenta cuentaOrigen = new Cuenta();
            cuentaOrigen.setNumeroCuenta("458952546");

            Cuenta cuentaDestino = new Cuenta();
            cuentaDestino.setNumeroCuenta("85215566");

            Transferencia t1 = new Transferencia();
            t1.setCuentaOrigen(cuentaOrigen);
            t1.setCuentaDestino(cuentaDestino);
            t1.setMonto(3855.25);

            cuentaOrigen.setTranferenciaDestino(List.of(t1));
            cuentaDestino.setTranferenciaOrigen(List.of(t1));

            this.cuentaService.insertarCuenta(cuentaOrigen);
            this.cuentaService.insertarCuenta(cuentaDestino);

            this.transferenciaService.insertarTransferencia(t1);

            return 0;

        }
    }

}
