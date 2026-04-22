package uce.edu.pa2.api.cine;

import jakarta.enterprise.context.Dependent;

@Dependent
public class GeneradorEtiqueta {
    private static int idSecuencia = 1;
    private int idInstancia;

    public GeneradorEtiqueta() {
        this.idInstancia = idSecuencia++;
        System.out.println("Construyendo nueva instancia");
    }

    public void imprimir() {
        System.out.println("....Imprimiendo etiqueta #" + idInstancia);
    }
}