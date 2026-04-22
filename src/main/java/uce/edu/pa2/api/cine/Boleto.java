package uce.edu.pa2.api.cine;

public class Boleto {
    private String cliente;
    private String pelicula;
    private double precio;
    private String correo;

    public Boleto(String cliente, String pelicula, double precio, String correo) {
        this.cliente = cliente;
        this.pelicula = pelicula;
        this.precio = precio;
        this.correo = correo;
    }

    public String getCliente() { 
        return cliente; 
    }

    public String getPelicula() { 
        return pelicula; 
    }

    public double getPrecio() { 
        return precio; 
    }

    public String getCorreo() { 
        return correo; 
    }
}