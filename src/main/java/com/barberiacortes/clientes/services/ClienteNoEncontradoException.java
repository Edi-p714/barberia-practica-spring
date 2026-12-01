package com.barberiacortes.clientes.services;


/** Se lanza cuando se pide un cliente con un id que no existe (HTTP 404). */
public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(Integer id) {
        super("No existe un cliente con id " + id);
    }

}
