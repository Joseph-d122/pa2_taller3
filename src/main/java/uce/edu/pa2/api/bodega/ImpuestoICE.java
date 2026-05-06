package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoICE implements ImpuestoEstrategia {
    @Override
    public double calcular(double monto) {
        return monto * 0.10; 
    }

    @Override
    public String getNombre() { 
        return "ICE (10%)"; 
    }
}