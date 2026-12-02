package com.barberiacortes.clientes.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barberiacortes.clientes.models.ClienteModel;
import com.barberiacortes.clientes.services.ClienteService;

import jakarta.validation.Valid;

/** Controlador REST del módulo de clientes. Recibe las peticiones HTTP,
 * Las entrega el servicio y responde en formato json. 
 * Ruta base: http://localhost:8080/clientes
 */
@RestController 
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired 
    private ClienteService clienteService;

    /** GET /clientes → lista todos los clientes. */
    @GetMapping 
    public List<ClienteModel> ListarClientes() {
        return clienteService.listarClientes();
    }

    /** GET /clientes/{id} → consulta un cliente. */
    @GetMapping("/{id}") 
    public ClienteModel buscarPorId(@PathVariable Integer id) {
        return clienteService.buscarPorId(id);
    }

    /** POST /clientes → Registra un cliente;
     * @Valid aplica las validaciones del modelo.
     */
    @PostMapping 
    public ResponseEntity<ClienteModel>registrarCliente(@Valid @RequestBody ClienteModel cliente) {
        ClienteModel creado = clienteService.registrarCliente(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    /** PUT /clientes/{id} → Actualiza un cliente. */
    @PutMapping("/{id}")
    public ClienteModel actualizarCliente(@Valid @RequestBody ClienteModel request, @PathVariable Integer id) {
        return clienteService.actualizarCliente(request, id);
    }

    /** DELETE /clientes/{id} → Elimina un cliente. */
    @DeleteMapping("/{id}")
    public Map<String, String> eliminarCliente(@PathVariable Integer id) {
        clienteService.eliminarCliente(id);
        return Map.of("mensaje", "Cliente eliminado");
    }
}
