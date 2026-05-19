package com.mx.Computadoras3.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.mx.Computadoras3.dominio.Computadora;

@Repository
public class ComputadoraDaoImpl implements IComputadoraDao {

    List<Computadora> lista = new ArrayList<Computadora>();

    @Override
    public void guardar(Computadora computadora) {

        lista.add(computadora);
    }

    @Override
    public void editar(Computadora computadora) {

        Computadora aux = buscar(computadora.getId());

        aux.setMarca(computadora.getMarca());
        aux.setModelo(computadora.getModelo());
        aux.setRam(computadora.getRam());
        aux.setProcesador(computadora.getProcesador());
        aux.setPrecio(computadora.getPrecio());
    }

    @Override
    public void eliminar(int id) {

        Computadora aux = buscar(id);

        lista.remove(aux);
    }

    @Override
    public Computadora buscar(int id) {

        for (Computadora c : lista) {

            if (c.getId() == id) {

                return c;
            }
        }

        return null;
    }

    @Override
    public List<Computadora> mostrar() {

        return lista;
    }

}