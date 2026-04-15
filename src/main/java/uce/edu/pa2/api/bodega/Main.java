package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain; // Importar anotación
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@QuarkusMain // Descomentado para que sea el punto de entrada
@ApplicationScoped
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        PedidoService pedidoService;

        @Override
        public int run(String... args) {
            Pedido pedido = new Pedido("Joseph Condor",
                    "Coca Cola", 1200, "danycondor851@gmail.com");

            this.pedidoService.registrar(pedido);
            return 0;
        }
    }
}
