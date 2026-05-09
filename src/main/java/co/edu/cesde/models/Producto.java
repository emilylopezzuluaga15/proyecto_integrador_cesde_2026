package co.edu.cesde.models;

import java.math.BigDecimal;

public class Producto {
    private final int idProducto;
    private final String nombreProducto;
    private final BigDecimal precioProducto;
    private int stock;

    private static int autoGeneradorId = 1;

    public Producto(String nombreProducto, BigDecimal precioProducto, int stock) {
        if (nombreProducto == null || nombreProducto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        }
        if (precioProducto == null || precioProducto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        this.idProducto = autoGeneradorId++;
        this.nombreProducto = nombreProducto;
        this.precioProducto = precioProducto;
        this.stock = stock;
    }

    // Getters
    public int getIdProducto() { return idProducto; }
    public String getNombreProducto() { return nombreProducto; }
    public BigDecimal getPrecioProducto() { return precioProducto; }
    public int getStock() { return stock; }

    public void descontarStock(int cantidad) {
        this.stock -= cantidad;
    }

    @Override
    public String toString() {
        return "Producto{id=" + idProducto + ", nombre='" + nombreProducto + "', precio=" + precioProducto + ", stock=" + stock + "}";
    }
}