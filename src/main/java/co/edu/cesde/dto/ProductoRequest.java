package co.edu.cesde.dto;

import java.math.BigDecimal;

public class ProductoRequest {

    private String nombre;
    private BigDecimal precio;
    private int cantidad;

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }
}