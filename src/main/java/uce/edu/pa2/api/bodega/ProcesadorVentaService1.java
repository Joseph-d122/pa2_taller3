package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaService1 {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    //Aqui como inyecto trakingVenta se crea un objeto
    @Inject
    private TrakingVenta trakingVenta;

    public void procesar(Venta venta) {

        this.trakingVenta.iniciar();
        //Inicia la venta
        System.out.println("Procesando pedido");
        //consultando el stock de cada item
        //Consultando en la base de datos
        //Finalizando la venta
        //Voy a simular un tiempo de demora
        try {
            Thread.sleep(100);
        } catch (Exception e) {
        }

        this.trakingVenta.finalizar();

        //resitrar estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
    }
}