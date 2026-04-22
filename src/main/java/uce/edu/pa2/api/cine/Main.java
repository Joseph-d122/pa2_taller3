package uce.edu.pa2.api.cine;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {
    public static void main(String[] args) {
        Quarkus.run(CineApp.class, args);
    }
}

class CineApp implements QuarkusApplication {
    
    @Inject 
    BoletoService boletoService;

    @Override
    public int run(String... args) {
        Boleto miBoleto1 = new Boleto("Joseph Condor", "Michael Jackson", 12.50, "jdcondorl@example.com");
        Boleto miBoleto2 = new Boleto("Ani Flores", "Batman", 4.50, "aniflores21@example.com");
        Boleto miBoleto3 = new Boleto("Marco Andrade", "Spiderman", 6.00, "marcoa@example.com");
        
         System.out.println("\n +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        boletoService.venderBoleto(miBoleto1, "tarjeta");
         System.out.println("\n +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        boletoService.venderBoleto(miBoleto2, "efectivo");
         System.out.println("\n +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        boletoService.venderBoleto(miBoleto3, "tarjeta");
        
        return 0;
    }
}