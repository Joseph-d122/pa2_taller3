package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@RequestScoped
public class PedidoService1 {

    @Inject
    Instance<ImpuestoEstrategia> extensionesImpuestos;

    public void generarFactura(double subtotal) {
        double totalImpuestos = 0;

        //Iria iterando mientras pongo los format con el  $%10.2f\n para poder tener los dos decimales exactos
        System.out.printf("Subtotal:           $%10.2f\n", subtotal); 
        System.out.println("Impuestos:");

        for (ImpuestoEstrategia impuesto : extensionesImpuestos) {
            double valor = impuesto.calcular(subtotal);
            totalImpuestos += valor;
            
            // Formateamos cada línea de impuesto para que imprima todos los impuestos
            System.out.printf("- %-15s: $%10.2f\n", impuesto.getNombre(), valor);
        }

        double totalFinal = subtotal + totalImpuestos;
        System.out.println("==================================");
        System.out.printf("TOTAL:              $%10.2f\n", totalFinal);
    }
}