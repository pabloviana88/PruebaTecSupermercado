package com.example.viana.PruebaTecSupermercado.service;

import com.example.viana.PruebaTecSupermercado.dto.SucursalDTO;

import java.util.List;

public interface ISucursalService {

    List<SucursalDTO> traerSucursales();
    SucursalDTO crearSucursal(SucursalDTO sucursalDTO);
    SucursalDTO actualizarSucursal(Long id,SucursalDTO sucursalDTO);
    void eliminarSucursal(Long id);
}
