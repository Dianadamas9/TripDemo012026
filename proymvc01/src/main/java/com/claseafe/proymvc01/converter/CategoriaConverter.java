package com.claseafe.proymvc01.converter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import com.claseafe.proymvc01.model.Categoria;
import com.claseafe.proymvc01.service.ICategoriaService;

@Component
public class CategoriaConverter implements Converter<String, Categoria> {

    @Autowired
    private ICategoriaService service;

    @Override
    public Categoria convert(String id) {

        if (id == null || id.isEmpty()) {
            return null;
        }

        Integer idCategoria = Integer.parseInt(id);

        return service.buscarTodos()
                .stream()
                .filter(c -> c.getId() == idCategoria)
                .findFirst()
                .orElse(null);
    }
}