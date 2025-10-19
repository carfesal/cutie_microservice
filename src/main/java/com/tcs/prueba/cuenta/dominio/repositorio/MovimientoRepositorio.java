/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.tcs.prueba.cuenta.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.tcs.prueba.cuenta.dominio.modelo.Movimiento;

/**
 *
 * @author Usuario
 */
public interface MovimientoRepositorio {
    Movimiento guardar(Movimiento movimiento);
    Optional<Movimiento> buscarPorId(Long id);
    void eliminar(Movimiento movimiento);
    List<Movimiento> buscarPorCuentaId(String cuentaId);
    List<Movimiento> buscarTodos();
}
