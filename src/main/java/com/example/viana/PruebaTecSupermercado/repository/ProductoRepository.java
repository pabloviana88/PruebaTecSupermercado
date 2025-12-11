package com.example.viana.PruebaTecSupermercado.repository;

import com.example.viana.PruebaTecSupermercado.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface ProductoRepository  extends JpaRepository<Producto,Long> {
    //Buscar producto por nombre
    Optional<Producto> findByNombre(String nombre);
}
