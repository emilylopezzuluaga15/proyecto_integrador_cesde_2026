package co.edu.cesde.config;

import co.edu.cesde.services.IClientesService;
import co.edu.cesde.services.IProductosService;
import co.edu.cesde.services.IVentasService;
import co.edu.cesde.services.impl.AlmacenVentas;
import co.edu.cesde.services.impl.ClientesServiceImpl;
import co.edu.cesde.services.impl.ProductosServiceImpl;
import co.edu.cesde.services.impl.VentasServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CreadorSistemaVentas {

    @Bean
    public AlmacenVentas almacenVentas() {
        return new AlmacenVentas();
    }

    @Bean
    public IClientesService clientesService(AlmacenVentas almacenVentas) {
        return new ClientesServiceImpl(almacenVentas);
    }

    @Bean
    public IProductosService productosService(AlmacenVentas almacenVentas) {
        return new ProductosServiceImpl(almacenVentas);
    }

    @Bean
    public IVentasService ventasService(AlmacenVentas almacenVentas) {
        return new VentasServiceImpl(almacenVentas);
    }
}