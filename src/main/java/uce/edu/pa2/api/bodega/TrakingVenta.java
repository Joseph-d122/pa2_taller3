package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.Dependent;

@Dependent
public class TrakingVenta {
    private long tiempoInicio=0;
    private long tiempoFinal=0;
    
    public void iniciar() {
        this.tiempoInicio = this.tiempoInicio+System.currentTimeMillis();
    }

    public void finalizar() {
        this.tiempoFinal= this.tiempoFinal+System.currentTimeMillis();
        long timepoEjecucion = tiempoFinal - this.tiempoInicio;
        System.out.println("Timepo ejecucion: " + timepoEjecucion+" ms");
    }
}
