package com.mx.Computadoras3.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Computadoras3.dao.IComputadoraDao;
import com.mx.Computadoras3.dominio.Computadora;

@Service
public class ComputadoraServiceImpl implements IComputadoraService {

    @Autowired
    IComputadoraDao dao;

    @Override
    public void guardar(Computadora computadora) {

        dao.guardar(computadora);
    }

    @Override
    public void editar(Computadora computadora) {

        dao.editar(computadora);
    }

    @Override
    public void eliminar(int id) {

        dao.eliminar(id);
    }

    @Override
    public Computadora buscar(int id) {

        return dao.buscar(id);
    }

    @Override
    public List<Computadora> mostrar() {

        return dao.mostrar();
    }

}