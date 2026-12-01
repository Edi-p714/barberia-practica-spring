package com.barberiacortes.clientes.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.barberiacortes.clientes.models.ClienteModel;

/**
 * Repositorio de clientes. Al heredar de JpaRepository, Spring genera
 * en tiempo de ejecución findAll, findById, save y deleteById.
 * Los métodos declarados aquí los arma Spring a partir de su nombre.
 */
@Repository
public interface IClienteRepository extends JpaRepository<ClienteModel, Integer> {

    /** ¿Ya existe un cliente con esta cédula? (al registrar) */
    boolean existsByCedula(String cedula);

    /** ¿Ya existe un cliente con este correo? (al registrar) */
    boolean existsByCorreo(String correo);

    /** ¿Otro cliente, distinto del que se actualiza, ya usa esta cédula? */
    boolean existsByCedulaAndIdClienteNot(String cedula, Integer idCliente);

    /** ¿Otro cliente, distinto del que se actualiza, ya usa este correo? */
    boolean existsByCorreoAndIdClienteNot(String correo, Integer idCliente);
}