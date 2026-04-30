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
    private ProcesadorVentaServiceTiempo procesadorVentaServiceTiempo;

    @Inject
    private InventarioService inventarioService;
        @Override
        public int run(String... args) {
            Venta venta1 = new Venta("Joseph Condor", 70);
            this.procesadorVentaServiceTiempo.procesar(venta1);
            //Mandamos a procesar venta, con el interceptor de medir tiempo, 
            // se va a medir el tiempo que tarda 
            //en procesar la venta, al finalizar la venta, se va 
            //a mostrar el tiempo total.
           //this.procesadorVentaServiceTiempo.reProcesar(venta1);

            //this.inventarioService.registrar(venta1);
            return 0;
        }
        
    }
}