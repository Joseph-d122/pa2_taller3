package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
 
@QuarkusMain
public class Main {

    public static void main(String[] args) {
 
        Quarkus.run(AppRunner.class, args);
 
    }
 
    public static class AppRunner implements QuarkusApplication {
        @Inject
        GestionDocumentalService service;

        @Override
        public int run(String... args) {
            service.procesar("contrato de compra.pdf");
            return 0;
        }
    }
}