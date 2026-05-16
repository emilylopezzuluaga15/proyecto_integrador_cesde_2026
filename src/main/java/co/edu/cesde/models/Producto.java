package co.edu.cesde.models;

import java.math.BigDecimal;

public class Producto {

    private final int idProducto;
    private final String nombreProducto;
    private final BigDecimal precioProducto;
    private int stock;

    private static int autoGeneradorId = 1;

    public Producto(String nombreProducto, BigDecimal precioProducto, int stock) {
        validarNombre(nombreProducto);
        validarPrecio(precioProducto);
        validarStock(stock);
        this.idProducto = autoGeneradorId++;
        this.nombreProducto = nombreProducto.trim();
        this.precioProducto = precioProducto;
        this.stock = stock;
    }

    private void validarNombre(String nombreProducto) {
        if (nombreProducto == null || nombreProducto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
    }

    private void validarPrecio(BigDecimal precioProducto) {
        if (precioProducto == null || precioProducto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio del producto debe ser mayor que cero.");
        }
    }

    private void validarStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock del producto no puede ser negativo.");
        }
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public BigDecimal getPrecioProducto() {
        return precioProducto;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public int getStock() {
        return stock;
    }

    public void descontarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a descontar debe ser mayor que cero.");
        }
        if (cantidad > stock) {
            throw new IllegalArgumentException("No se puede descontar más stock del disponible.");
        }
        this.stock -= cantidad;
    }

    @Override
    public String toString() {

        return "Producto{" +
                "id= " + idProducto +
                ", nombre='" + nombreProducto + '\'' +
                ", precio=" + precioProducto +
                ", cantidad=" + stock +
                '}';
    }

}
