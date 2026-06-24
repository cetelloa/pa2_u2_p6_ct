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

            // Cuenta cuentaOrigen = new Cuenta();
            // cuentaOrigen.setNumeroCuenta("0960430290");
            // cuentaOrigen.setSaldo(1000.0);
            // this.cuentaService.insertarCuenta(cuentaOrigen);

            // Cuenta cuentaDestino = new Cuenta();
            // cuentaDestino.setNumeroCuenta("0968013828");
            // cuentaDestino.setSaldo(800.0);
            // this.cuentaService.insertarCuenta(cuentaDestino);

            // Saldo cuentas antes de la transferencia
            Cuenta cuentaOrigen = this.cuentaService.buscarCuentaPorNumero("0960430290");
            System.out.println("Saldo cuenta origen antes de la transferencia: " + cuentaOrigen.getSaldo());

            Cuenta cuentaDestino = this.cuentaService.buscarCuentaPorNumero("0968013828");
            System.out.println("Saldo cuenta destino antes de la transferencia: " + cuentaDestino.getSaldo());

            System.out.println(
                    "Realizando transferencia de 200.00 desde la cuenta 0960430290 a la cuenta 0968013828...");
            this.transferenciaService.insertarTransferencia(
                    "0960430290",
                    "0968013828", 200.00);

            System.out.println("Transferencia realizada con éxito.");
            
            // Saldo cuentas después de la transferencia

            System.out.println("Saldo cuenta origen después de la transferencia: " + 
            this.cuentaService.buscarCuentaPorNumero("0960430290").getSaldo());
            System.out.println("Saldo cuenta destino después de la transferencia: " + 
            this.cuentaService.buscarCuentaPorNumero("0968013828").getSaldo());

            return 0;

        }
    }

}
