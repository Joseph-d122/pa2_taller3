package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoISD implements ImpuestoEstrategia {
    @Override
    public double calcular(double monto) {
        return monto * 0.05; 
    }

    @Override
    public String getNombre() { 
        return "ISD (5%)";
    }
}
