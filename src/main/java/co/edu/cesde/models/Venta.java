package co.edu.cesde.models;

public class Venta {

    private final int idVenta;
    private final Cliente cliente;
    private final Producto producto;
    private final int cantidadVendida;

    private static int autoGeneradorId = 1;

    public Venta(Cliente cliente, Producto producto, int cantidadVendida) {
        validarCliente(cliente);
        validarProducto(producto);
        validarCantidad(cantidadVendida);
        this.idVenta = autoGeneradorId++;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidadVendida = cantidadVendida;
    }

    private void validarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente de la venta no puede ser nulo.");
        }
    }

    private void validarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto de la venta no puede ser nulo.");
        }
    }

    private void validarCantidad(int cantidadVendida) {
        if (cantidadVendida <= 0) {
            throw new IllegalArgumentException("La cantidad vendida debe ser mayor que cero.");
        }
    }

    public Producto getProducto() {
        return producto;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public String toString() {
        return "Venta{" +
                "id=" + idVenta +
                ", cliente=" + cliente.getNombreCliente() +
                ", producto=" + producto.getNombreProducto() +
                ", cantidadVendida=" + cantidadVendida +
                '}';
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }
}
