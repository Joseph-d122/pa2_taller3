package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.Dependent;

@Dependent
public class TrakingVenta {
    private long tiempoInicio=0;
    private long tiempoFinal=0;
    private long tiempoTotalAcumulado=0;
    private int numeroOperaciones=0;
    
    public void iniciar() {
        this.tiempoInicio = System.currentTimeMillis();
    }

    public void finalizar() {
        this.tiempoFinal= System.currentTimeMillis();
        long timepoEjecucion = tiempoFinal - this.tiempoInicio;
        System.out.println("Timepo ejecucion: " + timepoEjecucion+" ms");

        this.tiempoTotalAcumulado += timepoEjecucion;
        this.numeroOperaciones++;

        System.out.println("Tiempo ejecucion: " + timepoEjecucion+" ms");
        System.out.println("Tiempo acumulado: " + this.tiempoTotalAcumulado+" ms");
        System.out.println("Cantidad de operaciones: " + this.numeroOperaciones);
    }
}
