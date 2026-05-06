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
        private ProcesadorCompraService procesadorCompraService;

        @Inject
        PedidoService1 pedidoService;

        @Override
        @jakarta.enterprise.context.control.ActivateRequestContext //Error contexto del request de Quarkus
        public int run(String... args) {
            //Compra comp1= new Compra("Joseph Condor", Double.valueOf(100));
            //procesadorCompraService.procesar(comp1);
            
            Compra miCompra = new Compra("Joseph Condor", 85.90);
            pedidoService.generarFactura(Double.valueOf(miCompra.getSubtotal()));
            return 0;
        }
        
    }
}