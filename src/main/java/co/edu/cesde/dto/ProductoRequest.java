package co.edu.cesde.dto;

public class ProductoRequest {
    private String nombre;
    private double precio;
    private int cantidad;

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return cantidad;
    }
}
