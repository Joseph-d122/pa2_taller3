package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaEnLineaService {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    // Tercera inyección de TrakingVenta (será una instancia nueva por ser @Dependent)
    @Inject
    private TrakingVenta trakingVenta;

    public void procesar(Venta venta) {
        this.trakingVenta.iniciar();
        
        System.out.println("Procesando Venta EN LINEA");
        // Simulación de validaciones de pago online y stock
        try {
            Thread.sleep(150); // Simula un tiempo de respuesta de API de pagos
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        this.trakingVenta.finalizar();

        // Registrar en las estadísticas que son @ApplicationScoped (Compartidas)
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
    }
}
