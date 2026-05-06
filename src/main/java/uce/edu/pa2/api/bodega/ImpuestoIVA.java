package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoIVA implements ImpuestoEstrategia {
    @Override
    public double calcular(double monto) {
        return monto * 0.15; 
    }

    @Override
    public String getNombre() { 
        return "IVA (15%)";
    }
}