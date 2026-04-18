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
 
        // Modelos de IoC
        // 1. DI
        @Inject
        private PedidoService1 pedidoService;
 
        //Cuando queremos definir el que y no el como, eso es interfaz
        // 2. Service locator (lookup)
        // private PedidoService pedidoService = CDI.current().select(PedidoService.class).get();
        //private PedidoService1 pedidoService = CDI.current().select(PedidoService1.class).get();
 
        @Inject
        private PagoTarjetaCredito pagoTc;

        @Inject
        private PagoEfectivo pagoE;

        @Override
        public int run(String... args) {
        
        // Pedido con destino -> Debería generar PDF
        Pedido p1 = new Pedido("Joseph", "PC", 500, "joseph@mail.com", 12345);
        pedidoService.registrar(p1, new PagoTarjetaCredito());

        // Pedido sin destino (null) -> Debería generar Papel Físico
        Pedido p2 = new Pedido("Dany", "Mouse", 20, null, 54321);
        pedidoService.registrar(p2, new PagoEfectivo());

        return 0;
        
        }
        
    }
}
//El pedido va a ser pagado con diferentes medios de pago: tarjeta o efectivo

//Cuando utilizar el Inject y cuando el new dentro de registrar?  Cuando hay logica detras tomamos el primero
//Donde se compare codigo y se decida, 
//El pedido emitira un comprobante va a ser un PDF digital y el otro un papel fisico
//Si el cliente tiene un destino registrado, se envia un comprobante en PDF, si no tiene un destino(vacio o null) se imprime un papel fisico