package uce.edu.pa2.api.cine;

import jakarta.inject.Singleton;

@Singleton
public class ContadorBoletos {
    private int totalVendidos = 0;

    public ContadorBoletos() {
        System.out.println("Construyendo la instancia única");
    }

    public void registrarVenta() {
        totalVendidos++;
    }

    public int getTotalVendidos() {
        return totalVendidos;
    }
}