package uce.edu.pa2.api.cine;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GeneradorQR implements GeneradorBoleto {
    @Override
    public void generar(Boleto boleto) {
        System.out.println("Generando QR para el celular de " + boleto.getCliente());
    }
}