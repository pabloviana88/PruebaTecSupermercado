package com.example.viana.PruebaTecSupermercado.service;

import com.example.viana.PruebaTecSupermercado.dto.VentaDTO;

import java.util.List;

public interface IVentaService {

    List<VentaDTO> traerVentas();
    VentaDTO crearVenta(VentaDTO ventaDTO);
    VentaDTO actualizar(Long id, VentaDTO ventaDTO);

    void eliminar(Long id);
}
