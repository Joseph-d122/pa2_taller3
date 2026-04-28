package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaServiceTiempo {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    @MedirTiempo //con esta anotacion indico que quiero medir el tiempo de este metodo
    //antes de iniciar el metodo, se ejecuta el metodo del interceptor, y despues de finalizar el metodo.
    public void procesar(Venta venta) {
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

        //resitrar estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("Final del pedido");
    }

    @MedirTiempo
    public void reProcesar(Venta venta) {
        //Inicia la venta
        System.out.println("Reprocesando pedido");
        //consultando el stock de cada item
        //Consultando en la base de datos
        //Finalizando la venta
        //Voy a simular un tiempo de demora
        try {
            Thread.sleep(250);
        } catch (Exception e) {
        
        }

        //resitrar estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("Finalizando el reproceso");
    }
}