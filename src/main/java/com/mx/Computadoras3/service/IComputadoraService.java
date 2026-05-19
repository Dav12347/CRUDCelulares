package com.mx.Computadoras3.service;

import java.util.List;

import com.mx.Computadoras3.dominio.Computadora;

public interface IComputadoraService {

    public void guardar(Computadora computadora);

    public void editar(Computadora computadora);

    public void eliminar(int id);

    public Computadora buscar(int id);

    public List<Computadora> mostrar();

}