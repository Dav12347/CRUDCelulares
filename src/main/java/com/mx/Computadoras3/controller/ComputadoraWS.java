package com.mx.Computadoras3.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mx.Computadoras3.dominio.Computadora;
import com.mx.Computadoras3.service.IComputadoraService;

@RestController
@RequestMapping(path = "ComputadoraWS")
public class ComputadoraWS {

    @Autowired
    IComputadoraService service;

    // GUARDAR
    @PostMapping
    public void guardar(@RequestBody Computadora computadora) {

        service.guardar(computadora);
    }

    // MOSTRAR
    @GetMapping
    public List<Computadora> mostrar() {

        return service.mostrar();
    }

    // BUSCAR
    @GetMapping(path = "{id}")
    public Computadora buscar(@PathVariable int id) {

        return service.buscar(id);
    }

    // EDITAR
    @PutMapping
    public void editar(@RequestBody Computadora computadora) {

        service.editar(computadora);
    }

    // ELIMINAR
    @DeleteMapping(path = "{id}")
    public void eliminar(@PathVariable int id) {

        service.eliminar(id);
    }

}