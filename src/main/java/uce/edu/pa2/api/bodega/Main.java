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
        private AmbitoAplicacion ambitoAplicacion;

        @Inject
        private ClaseIntermedia claseIntermedia;

        @Inject
        private AmbitoRequest ambitoRequest;

        @Inject
        private AmbitoInyect ambitoInyect;

        @Inject
        private AmbitoSingleton anbitoSingleton;

        @Override
        public int run(String... args) {
            
            System.out.println(this.ambitoAplicacion);
           
            System.out.println(this.ambitoAplicacion.incrementar());
            System.out.println(this.ambitoAplicacion.incrementar());
            System.out.println(this.ambitoAplicacion.incrementar());

            this.claseIntermedia.imprimirObjetoValor();

            /*System.out.println("+++++++AMBITO REQUEST+++++++++++++++");
            System.out.println(this.ambitoRequest.incrementar());
            System.out.println(this.ambitoRequest.incrementar());
            System.out.println(this.ambitoRequest.incrementar());*/ 

            System.err.println("+++++++AMBITO INYECT+++++++++++++++");
            System.out.println(this.ambitoInyect.incrementar());
            System.out.println(this.ambitoInyect.incrementar());
            System.out.println(this.ambitoInyect.incrementar());

            this.claseIntermedia.imprimirObjetoValorInject();

            System.err.println("+++++++ANBITO SINGLETON+++++++++++++++");
            System.out.println(this.anbitoSingleton);
            System.out.println(this.anbitoSingleton.incrementar());
            System.out.println(this.anbitoSingleton.incrementar());
            System.out.println(this.anbitoSingleton.incrementar());

            this.claseIntermedia.imprimirObjetoValorSingleton();

            return 0;
        }
        
    }
}
//El pedido va a ser pagado con diferentes medios de pago: tarjeta o efectivo

//Cuando utilizar el Inject y cuando el new dentro de registrar?  Cuando hay logica detras tomamos el primero
//Donde se compare codigo y se decida, 
//El pedido emitira un comprobante va a ser un PDF digital y el otro un papel fisico
//Si el cliente tiene un destino registrado, se envia un comprobante en PDF, si no tiene un destino(vacio o null) se imprime un papel fisico