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
    private ProcesadorVentaService procesadorVentaService;

    @Inject
    private ProcesadorVentaService1 procesadorVentaService1;

    @Inject
    private ProcesadorVentaEnLineaService procesadorVentaEnLineaService;

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

        @Override
        public int run(String... args) {
            Venta venta1 = new Venta("Joseph Condor", 70);
            this.procesadorVentaService.procesar(venta1);

            Venta venta2 = new Venta("Daniel Teran", 40);
            this.procesadorVentaService.procesar(venta2);

            Venta venta3 = new Venta("Pablo Castillo", 20);      
            this.procesadorVentaService.procesar(venta3);


            //Como ya es otro bean se establece otro objeto de trakingVenta, entonces no se acumula el tiempo total de las ventas, sino que cada servicio tiene su propio tiempo total acumulado.
            Venta venta4 = new Venta("Pablo Castillo", 20);
            this.procesadorVentaService1.procesar(venta4);

            Venta venta5 = new Venta("Pablo Castillo", 20);
            this.procesadorVentaService1.procesar(venta5);

            Venta venta6 = new Venta("Cliente Web", 100);
            this.procesadorVentaEnLineaService.procesar(venta6);
            

            //this.estadisticasVentasGlobales.registrarVenta(venta1.getTotal());
            this.estadisticasVentasGlobales.mostrarEstadisticasGlobales();
            return 0;
        }
        
    }
}
//Procesador venta en linea service y hacer que se inyecte por tercera vez el traking service

//En traking da lo mismo con depentent o application scoped, porque se inyecta solo una vez
//en ProcesadorVentaService, pero si lo inyectamos en otro servicio se crea otro objeto, 
//entonces no se acumula el tiempo total de las ventas, sino que cada servicio tiene su propio tiempo total acumulado.