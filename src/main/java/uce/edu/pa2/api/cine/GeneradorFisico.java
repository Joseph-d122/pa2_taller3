package uce.edu.pa2.api.cine;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GeneradorFisico implements GeneradorBoleto {
    @Override
    public void generar(Boleto boleto) {
        System.out.println("Imprimiendo boleto físico...");
    }
}