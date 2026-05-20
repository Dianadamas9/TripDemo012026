package com.claseafe.proymvc01;

import com.claseafe.proymvc01.model.Categoria;
import com.claseafe.proymvc01.model.Trip;
import com.claseafe.proymvc01.repository.CategoriaRepository;
import com.claseafe.proymvc01.repository.TripRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JpaDemoApplication implements CommandLineRunner {

    @Autowired
    private CategoriaRepository repoCategoria;
    
    @Autowired
    private TripRepository repoTrip;

    public static void main(String[] args) {
        SpringApplication.run(JpaDemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        guardarVarias();
        obtenerTodos();
        buscarPorEstatus();
        buscarDestacados();
        buscarPorCosto();
    }
    
    private void buscarPorCosto() {
        List<Trip> lista = repoTrip.findByCostoBetween(50, 200);

        for (Trip t : lista) {
            System.out.println("💰 Económico: " + t.getNombre());
        }
    }
    
    private void buscarDestacados() {
        List<Trip> lista = repoTrip.findByDestacado(1);

        for (Trip t : lista) {
            System.out.println("⭐ Destacado: " + t.getNombre());
        }
    }
    
    private void buscarPorEstatus() {
        List<Trip> lista = repoTrip.findByEstatus("Aprobado");

        for (Trip t : lista) {
            System.out.println("Trip: " + t.getNombre());
        }
    }
    
    private void guardar() {
        Categoria categoria = new Categoria();
        categoria.setNombre("Trips en la playa");
        categoria.setDescripcion("Todo tipo de paseos en la playa");

        repoCategoria.save(categoria);

        System.out.println("✅ Categoría guardada");
    }
    
    private void buscarPorId() {
        var categoria = repoCategoria.findById(1);

        if (categoria.isPresent()) {
            System.out.println("Encontrado: " + categoria.get().getNombre());
        } else {
            System.out.println("No existe");
        }
    }
    
    private void actualizar() {
        Categoria categoria = repoCategoria.findById(1).orElse(null);

        if (categoria != null) {
            categoria.setNombre("Playa actualizada");
            categoria.setDescripcion("Nuevo texto actualizado");

            repoCategoria.save(categoria);

            System.out.println("✅ Actualizado");
        } else {
            System.out.println("No existe el ID");
        }
    }
    
    private void eliminarPorId() {
        repoCategoria.deleteById(1);
        System.out.println("🗑 Eliminado");
    }
    
    private void contar() {
        long total = repoCategoria.count();
        System.out.println("Total de categorías: " + total);
    }
    
    private void obtenerTodos() {
        Iterable<Categoria> lista = repoCategoria.findAll();

        for (Categoria c : lista) {
            System.out.println(
                "ID: " + c.getId() +
                " | Nombre: " + c.getNombre() +
                " | Descripción: " + c.getDescripcion()
            );
        }
    }
    
    private void existe() {
        boolean existe = repoCategoria.existsById(1);
        System.out.println("¿Existe ID 1?: " + existe);
    }
    
    private void guardarVarias() {

        Categoria c1 = new Categoria();
        c1.setNombre("Montaña");
        c1.setDescripcion("Viajes a la montaña");

        Categoria c2 = new Categoria();
        c2.setNombre("Ciudad");
        c2.setDescripcion("Tours urbanos");

        repoCategoria.saveAll(java.util.List.of(c1, c2));


        Trip t1 = new Trip();
        t1.setNombre("Escalada en volcán");
        t1.setDescripcion("Aventura extrema");
        t1.setCosto(200);
        t1.setEstatus("Aprobado");
        t1.setDestacado(1);
        t1.setCategoria(c1);

        Trip t2 = new Trip();
        t2.setNombre("Tour en la ciudad");
        t2.setDescripcion("Recorrido cultural");
        t2.setCosto(80);
        t2.setEstatus("Aprobado");
        t2.setDestacado(0);
        t2.setCategoria(c2);

        repoTrip.saveAll(java.util.List.of(t1, t2));

        System.out.println("✅ Categorías y Trips guardados");
    }
}