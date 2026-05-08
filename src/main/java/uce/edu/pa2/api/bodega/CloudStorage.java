package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Alternative;
import jakarta.annotation.Priority;

@ApplicationScoped
@Alternative
@Priority(5) // Prioridad alta: Quarkus elegirá esta por defecto
public class CloudStorage implements AlmacenamientoEstrategia {
    @Override
    public void guardar(String nombre) {
        System.out.println("Conexión: Establecida con región us1");
        System.out.println("Objeto: " + nombre);
        System.out.println("Archivo sincronizado con exito....");
    }
}
