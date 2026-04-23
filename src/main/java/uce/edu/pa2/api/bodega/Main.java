package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
 
@QuarkusMain
public class Main {
 

    

    public static void main(String[] args) {
 
        Quarkus.run(App.class, args);
 
    }
 

    public static class App implements QuarkusApplication {

    @Inject
    private ProcesadorVentaService procesadorVentaService;

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

        @Override
        public int run(String... args) {
            Venta venta1 = new Venta("Joseph Condor", 70);
            this.procesadorVentaService.procesar(venta1);

            Venta venta2 = new Venta("Daniel Teran", 40);
            this.procesadorVentaService.procesar(venta2);

            Venta venta3 = new Venta("Pablo Castillo", 20);      
            this.procesadorVentaService.procesar(venta3);

            this.estadisticasVentasGlobales.mostrarEstadisticasGlobales();
            return 0;
        }
        
    }
}