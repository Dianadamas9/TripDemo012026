package com.claseafe.proymvc01.service;

import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.claseafe.proymvc01.model.Trip;

@Service
public class TripServiceImpl implements ITripService {

    private List<Trip> lista = null;

    public TripServiceImpl() {

        lista = new LinkedList<>();

        Trip trip1 = new Trip();
        trip1.setId(1);
        trip1.setNombre("Rapel en Volcatenango");
        trip1.setDescripcion("Hacer rapel en los circuitos de Volcatenango");
        trip1.setCosto(5.0);
        trip1.setDestacado(1);

        Trip trip2 = new Trip();
        trip2.setId(2);
        trip2.setNombre("Caminata al Boquerón");
        trip2.setDescripcion("Recorrido guiado por el volcán de San Salvador");
        trip2.setCosto(3.0);
        trip2.setDestacado(1);

        Trip trip3 = new Trip();
        trip3.setId(3);
        trip3.setNombre("Ruta de las Flores");
        trip3.setDescripcion("Tour turístico por pueblos");
        trip3.setCosto(10.0);
        trip3.setDestacado(0);

        lista.add(trip1);
        lista.add(trip2);
        lista.add(trip3);
    }

    @Override
    public List<Trip> buscarTodos() {
        return lista;
    }

    @Override
    public void guardar(Trip trip) {
        lista.add(trip);
    }

    @Override
    public void eliminar(int idTrip) {

        Trip temp = null;

        for (Trip t : lista) {
            if (t.getId() == idTrip) {
                temp = t;
                break;
            }
        }

        if (temp != null) {
            lista.remove(temp);
        }
    }

    @Override
    public Trip buscarPorId(int idTrip) {

        for (Trip t : lista) {
            if (t.getId() == idTrip) {
                return t;
            }
        }

        return null;
    }
}