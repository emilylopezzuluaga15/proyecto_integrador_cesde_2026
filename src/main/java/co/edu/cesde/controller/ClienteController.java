package co.edu.cesde.controllers;

import co.edu.cesde.dto.ClienteRequest;
import co.edu.cesde.models.Cliente;
import co.edu.cesde.services.IClientesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final IClientesService clientesService;

    public ClienteController(IClientesService clientesService) {
        this.clientesService = clientesService;
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listar() {
        return ResponseEntity.ok(clientesService.listarClientes());
    }

    @PostMapping
    public ResponseEntity<String> registrar(@RequestBody ClienteRequest request) {
        clientesService.registrarCliente(new Cliente(request.getNombre()));
        return ResponseEntity.status(HttpStatus.CREATED).body("Cliente registrado");
    }
}