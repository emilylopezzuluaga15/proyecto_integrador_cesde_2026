package co.edu.cesde.services;

import co.edu.cesde.models.Producto;
import co.edu.cesde.models.Venta;
import java.math.BigDecimal;
import java.util.List;

public interface IVentasService {
    // Cambio: de boolean a void según el contrato de la clase
    boolean registrarVenta(Venta venta);

    List<Venta> listarVentas();
    int ventasPorProducto(int idProducto);
    BigDecimal totalVendido();
    Producto productoMasVendido();
}