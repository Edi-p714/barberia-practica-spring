package com.barberiacortes.clientes.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.barberiacortes.clientes.models.ClienteModel;
import com.barberiacortes.clientes.repositories.IClienteRepository;


/** Lógica de negocio del módulo de clientes: es la capa que habla con el
 * repositorio. Aquí se verifican los datos únicos y se cifra la contraseña.
 */
@Service 
public class ClienteService {

    /** Spring crea el repositorio y lo inyecta (inyección de dependencias). */
    @Autowired 
    private IClienteRepository clienteRepository;

    /** Cifrador BCrypt registrado en ClientesApplication. */
    @Autowired 
    private PasswordEncoder passwordEncoder;

    // ---------------------------- GET ----------------------------
    /** Devuelve todos los clientes registrados. */
    public List<ClienteModel> listarClientes() {
        return clienteRepository.findAll();
    }

    /** Devuelve un cliente por su id, o lanza 404 si no existe. */
    public ClienteModel buscarPorId(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNoEncontradoException(id));
    }

    // ---------------------------- POST ----------------------------
    /** Registra un cliente nuevo (CU-01). */
    public ClienteModel registrarCliente(ClienteModel cliente) {
        if (clienteRepository.existsByCedula(cliente.getCedula())) {
            throw new DatoDuplicadoException("Ya existe un cliente con la cédula " + cliente.getCedula());
        }
        if (clienteRepository.existsByCorreo(cliente.getCorreo())) {
            throw new DatoDuplicadoException("Ya existe un cliente con el correo " + cliente.getCorreo());
        }
        cliente.setIdCliente(null); // el id lo asigna MySQL, nunca el usuario

        cliente.setContrasena(passwordEncoder.encode(cliente.getContrasena()));
        return clienteRepository.save(cliente);
    }

    // ---------------------------- PUT ----------------------------
    /** Actualiza todos los datos de un cliente existente. */
    public ClienteModel actualizarCliente(ClienteModel request, Integer id) {
        ClienteModel cliente = buscarPorId(id);
        if (clienteRepository.existsByCedulaAndIdClienteNot(request.getCedula(), id)) {
            throw new DatoDuplicadoException("Otro cliente ya tiene la cédula " + request.getCedula());
        }
        if (clienteRepository.existsByCorreoAndIdClienteNot(request.getCorreo(), id)) {
            throw new DatoDuplicadoException("Otro cliente ya tiene el correo " + request.getCorreo());
        }

        cliente.setCedula(request.getCedula());
        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setTelefono(request.getTelefono());
        cliente.setCorreo(request.getCorreo());
        cliente.setContrasena(passwordEncoder.encode(request.getContrasena()));
        return clienteRepository.save(cliente);
    }

    // ---------------------------- DELETE ----------------------------
    /** Elimina un cliente por su id, o lanza 404 si no existe. */
    public void eliminarCliente(Integer id) {
        ClienteModel cliente = buscarPorId(id);
        clienteRepository.delete(cliente);
    }

}
