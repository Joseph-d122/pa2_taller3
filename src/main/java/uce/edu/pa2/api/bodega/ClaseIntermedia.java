package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClaseIntermedia {

    @Inject
    private AmbitoAplicacion ambitoAplicacion;

    @Inject
    private AmbitoInyect ambitoInyect;

    @Inject
    private AmbitoSingleton ambitoSingleton;

    public void imprimirObjetoValor() {
        System.out.println(this.ambitoAplicacion);
        System.out.println(this.ambitoAplicacion.incrementar());
    }

    public void imprimirObjetoValorInject() {
        System.out.println(this.ambitoInyect);
        System.out.println(this.ambitoInyect.incrementar());
    }

    public void imprimirObjetoValorSingleton() {
        System.out.println(this.ambitoSingleton);
        System.out.println(this.ambitoSingleton.incrementar());
    }
}