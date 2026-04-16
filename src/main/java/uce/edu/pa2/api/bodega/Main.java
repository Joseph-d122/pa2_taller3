package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;
 
@QuarkusMain
public class Main {
 
    public static void main(String[] args) {
 
        Quarkus.run(App.class, args);
 
    }
 
    public static class App implements QuarkusApplication {
 
        // Modelos de IoC
        // 1. DI
        @Inject
        private PedidoService1 pedidoService;
 
        // 2. Service locator (lookup)
        // private PedidoService pedidoService = CDI.current().select(PedidoService.class).get();
        //private PedidoService1 pedidoService = CDI.current().select(PedidoService1.class).get();
 
        @Override
        public int run(String... args) {
        
        PedidoService1 pedidoService = CDI.current().select(PedidoService1.class).get();
        
        Pedido pedido1 = new Pedido("Joseph Condor", "Coca Cola", 1200,"danycondor851@gmail.com", 964515354);
        Pedido pedido2 = new Pedido("Joseph Condor", "Coca Cola", 80,"danycondor851@gmail.com", 964515354);
        Pedido pedido3 = new Pedido("Joseph Condor", "Coca Cola", 10,"danycondor851@gmail.com", 964515354);

        pedidoService.registrar(pedido1);
        pedidoService.registrar(pedido2);
        pedidoService.registrar(pedido3);

        return 0;
        
        }

        

        
    }
}
//el que se encarga de las dependencias y el ciclo de vida de un Bean es el contenedor