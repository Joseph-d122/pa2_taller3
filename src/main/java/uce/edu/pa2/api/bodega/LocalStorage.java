package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.annotation.Priority;

@ApplicationScoped
@Priority(1) // Prioridad baja
public class LocalStorage implements AlmacenamientoEstrategia {
    @Override
    public void guardar(String nombre) {
        System.out.println("Guardando '" + nombre + "' en el DISCO C:");
    }
}
