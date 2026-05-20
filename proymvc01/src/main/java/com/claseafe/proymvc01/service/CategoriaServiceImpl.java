package com.claseafe.proymvc01.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.claseafe.proymvc01.model.Categoria;

@Service
public class CategoriaServiceImpl implements ICategoriaService {

    private List<Categoria> lista = new ArrayList<>();

    public CategoriaServiceImpl() {

        Categoria cat1 = new Categoria();
        cat1.setId(1);
        cat1.setNombre("En la Playa");

        Categoria cat2 = new Categoria();
        cat2.setId(2);
        cat2.setNombre("En la Ciudad");

        Categoria cat3 = new Categoria();
        cat3.setId(3);
        cat3.setNombre("En la Montaña");

        lista.add(cat1);
        lista.add(cat2);
        lista.add(cat3);
    }

    @Override
    public List<Categoria> buscarTodos() {
        return lista;
    }
}