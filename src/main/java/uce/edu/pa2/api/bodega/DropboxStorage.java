package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.annotation.Priority;

@ApplicationScoped
@Priority(3) 
public class DropboxStorage implements AlmacenamientoEstrategia {

    @Override
    public void guardar(String nombre) {
        System.out.println("Token: Verificando credenciales ...");
        System.out.println("Ruta: /Apps/QuarkusUploads/" + nombre);
        System.out.println("Archivo subido a la carpeta compartida.....");
    }
}
