package com.barberiacortes.clientes.services;


/** Se lanza cuando la cédula o el correo ya stán registrados (HTTP 409). */
public class DatoDuplicadoException extends RuntimeException {

    public DatoDuplicadoException(String mensaje) {
        super(mensaje);
    }

}
