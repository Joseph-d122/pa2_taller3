package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class InventarioService {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    @MedirTiempo
    public void registrar(Venta venta) {
        //Inicia la venta
        System.out.println("Registrando inventario");
        //consultando el stock de cada item
        //Consultando en la base de datos
        //Finalizando la venta
        //Voy a simular un tiempo de demora
        try {
            Thread.sleep(500);
        } catch (Exception e) {
        
        }
        //resitrar estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        //resitrar estadisticas
        System.out.println("Final del registro de inventario");
    }

}
