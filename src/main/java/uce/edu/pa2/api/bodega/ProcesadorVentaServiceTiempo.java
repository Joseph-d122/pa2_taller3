package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaServiceTiempo {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    @MedirTiempo //con esta anotacion indico que quiero medir el tiempo de este metodo
    //antes de iniciar el metodo, se ejecuta el metodo del interceptor, y despues de finalizar el metodo.
    
    @Log
    //Si tengo dos interceptores debo ir a los interceptores y ver el orden de ejecucion, porque el orden de ejecucion no es el mismo que el orden de declaracion, 
    //sino que depende del orden de las anotaciones en el metodo, es decir, si tengo @MedirTiempo y @Log, el interceptor de @MedirTiempo se va a ejecutar antes que el interceptor de @Log, porque @MedirTiempo esta antes que @Log en el metodo.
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
        //this.reProcesar(venta);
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