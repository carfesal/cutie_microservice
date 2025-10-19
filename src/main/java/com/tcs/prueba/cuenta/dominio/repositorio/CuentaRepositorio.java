/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.tcs.prueba.cuenta.dominio.repositorio;

import java.lang.foreign.Linker.Option;
import java.util.List;
import java.util.Optional;

import com.tcs.prueba.cuenta.dominio.modelo.Cuenta;

/**
 *
 * @author Usuario
 */
public interface CuentaRepositorio {
    Cuenta guardar(Cuenta cuenta);
    Optional<Cuenta> buscarPorNumeroCuenta(String numeroCuenta);
    Optional<Cuenta> buscarPorId(Long id);
    void eliminar(Cuenta cuenta);
    List<Cuenta> buscarPorClienteId(String clienteId);
    List<Cuenta> buscarTodos();
}
