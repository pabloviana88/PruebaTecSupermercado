package com.example.viana.PruebaTecSupermercado.service;

import com.example.viana.PruebaTecSupermercado.dto.ProductoDTO;
import com.example.viana.PruebaTecSupermercado.exception.NotFoundException;
import com.example.viana.PruebaTecSupermercado.mapper.Mapper;
import com.example.viana.PruebaTecSupermercado.model.Producto;
import com.example.viana.PruebaTecSupermercado.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService{

    @Autowired(required=true)
    private ProductoRepository repo;

    @Override
    public List<ProductoDTO> traerProductos() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDTO) {
        Producto prod = Producto.builder()
                .nombre(productoDTO.getNombre())
                .categoria(productoDTO.getCategoria())
                .precio(productoDTO.getPrecio())
                .cantidad(productoDTO.getCantidad())
                .build();
        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO) {
        Producto prod = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        prod.setNombre(productoDTO.getNombre());
        prod.setCategoria(productoDTO.getCategoria());
        prod.setCantidad(productoDTO.getCantidad());
        prod.setPrecio(prod.getPrecio());

        return Mapper.toDTO(repo.save(prod));


    }

    @Override
    public void eliminarProducto(Long id) {
         if (!repo.existsById(id)) {
             throw new NotFoundException("Producto no encontrado para eliminar");
         }
         repo.deleteById(id);
    }
}
