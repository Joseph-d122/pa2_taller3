package uce.edu.pa2.api.cine;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@ApplicationScoped
public class BoletoService {

    @Inject
    private NotificadorCine notificador;
    
    @Inject
    private BoletoSelector selector;

    @Inject
    private ContadorBoletos contador;

    // El Instance es para pedir una nueva instancia al @Dependent cuando queramos
    @Inject
    private Instance<GeneradorEtiqueta> generadorEtiqueta;

    public BoletoService() {
        System.out.println("Construyendo  BoletoService...");
    }

    public void venderBoleto(Boleto boleto, String tipoPago) {
        System.out.println("Procesando Venta de: " + boleto.getCliente());
        
        GeneradorBoleto generador = selector.seleccionar(tipoPago);
        generador.generar(boleto);
        
        GeneradorEtiqueta etiqueta = generadorEtiqueta.get(); 
        etiqueta.imprimir();

        contador.registrarVenta();
        
        notificador.enviarConfirmacion(boleto.getCorreo(), 
            "Tu entrada está lista. Eres el cliente #" + contador.getTotalVendidos() + " del día.");
    }
}