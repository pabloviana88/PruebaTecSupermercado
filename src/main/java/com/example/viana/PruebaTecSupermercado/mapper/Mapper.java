package com.example.viana.PruebaTecSupermercado.mapper;

import com.example.viana.PruebaTecSupermercado.dto.DetalleVentaDTO;
import com.example.viana.PruebaTecSupermercado.dto.ProductoDTO;
import com.example.viana.PruebaTecSupermercado.dto.SucursalDTO;
import com.example.viana.PruebaTecSupermercado.dto.VentaDTO;
import com.example.viana.PruebaTecSupermercado.model.Producto;
import com.example.viana.PruebaTecSupermercado.model.Sucursal;
import com.example.viana.PruebaTecSupermercado.model.Venta;


import java.util.stream.Collectors;

public class Mapper {
    // MApeo de Producto a ProductoDTO
    public static ProductoDTO toDTO(Producto p){
        if ( p == null) return null;

        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .cantidad(p.getCantidad())
                .build();

    }

    //Mapeo de Venta a VentaDTO
   public static VentaDTO toDTO(Venta v){
        if (v == null) return null;
        var detalle = v.getDetalle().stream().map( det ->
                DetalleVentaDTO.builder()
                        .id(det.getProd().getId())
                        .nombreProd(det.getProd().getNombre())
                        .cantProd(det.getCantProd())
                        .precio(det.getPrecio())
                        .subtotal(det.getPrecio() * det.getCantProd())
                        .build()
        ).collect(Collectors.toList());

        var total = detalle.stream()
                .map(DetalleVentaDTO::getSubtotal)
                .reduce(0.0 , Double::sum);

        return VentaDTO.builder()
                .id(v.getId())
                .fecha(v.getFecha())
                .idSucursal(v.getSucursal().getId())
                .estado(v.getEstado())
                .detalle(detalle)
                .total(total)
                .build();


   }

    // Mapeo de Venta a VentaDTO
    public static SucursalDTO toDTO(Sucursal s){
        if (s == null) return null;

        return SucursalDTO.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }
}
