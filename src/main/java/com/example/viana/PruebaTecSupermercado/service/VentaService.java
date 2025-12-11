package com.example.viana.PruebaTecSupermercado.service;

import com.example.viana.PruebaTecSupermercado.dto.DetalleVentaDTO;
import com.example.viana.PruebaTecSupermercado.dto.VentaDTO;
import com.example.viana.PruebaTecSupermercado.mapper.Mapper;
import com.example.viana.PruebaTecSupermercado.model.DetalleVenta;
import com.example.viana.PruebaTecSupermercado.model.Producto;
import com.example.viana.PruebaTecSupermercado.model.Sucursal;
import com.example.viana.PruebaTecSupermercado.model.Venta;
import com.example.viana.PruebaTecSupermercado.repository.ProductoRepository;
import com.example.viana.PruebaTecSupermercado.repository.SucursalRepository;
import com.example.viana.PruebaTecSupermercado.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService{

    @Autowired(required=true)
    private VentaRepository ventaRepo;
    @Autowired(required=true)
    private ProductoRepository productoRpo;
    @Autowired(required=true)
    private SucursalRepository sucursalRepo;


    @Override
    public List<VentaDTO> traerVentas() {
        List<Venta> ventas = ventaRepo.findAll();
        List<VentaDTO> ventasDto = new ArrayList<>();

        VentaDTO dto;
        for (Venta v : ventas) {
            dto = Mapper.toDTO(v);
            ventasDto.add (dto);
        }
        return  ventasDto;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDTO) {
        Double totalCalculado = 0.0;

        //Validaciones
        if(ventaDTO == null) throw new RuntimeException("VentaDTO es null");
        if (ventaDTO.getIdSucursal() == null) throw  new RuntimeException("Debe indicar la sucursal");
        if (ventaDTO.getDetalle() == null || ventaDTO.getDetalle().isEmpty()) throw new RuntimeException("Debe incluir al menos un producto");

        //Buscar Sucursal
        Sucursal suc = sucursalRepo.findById(ventaDTO.getIdSucursal()).orElse(null);
         if (suc == null){
             throw new RuntimeException("Sucursal no encontrado");
         }

         //Crear la venta
        Venta vent = new Venta();
         vent.setFecha(ventaDTO.getFecha());
         vent.setEstado(ventaDTO.getEstado());
         vent.setSucursal(suc);
         vent.setTotal(vent.getTotal());

         //Lista de detalles
        //--> Acá estan los productos

        List<DetalleVenta> detalles = new ArrayList<>();

        for (DetalleVentaDTO deDTO: ventaDTO.getDetalle()){
            // Buscar producto por id (tu detDTO usa id como de producto)
            Producto  p = productoRpo.findByNombre(deDTO.getNombreProd()).orElse(null);
            if (p == null)
            {throw  new RuntimeException("Producto no encontrado: " + deDTO.getNombreProd());}

            //Crear detalle
            DetalleVenta detalleVent = new DetalleVenta();
            detalleVent.setProd(p);
            detalleVent.setPrecio(deDTO.getPrecio());
            detalleVent.setCantProd(deDTO.getCantProd());
            detalleVent.setVenta(vent);

            detalles.add(detalleVent);
            totalCalculado = totalCalculado+(deDTO.getPrecio() * deDTO.getCantProd());

        }
        //Seteamos la lista de detalles Venta
        vent.setDetalle(detalles);

        //guardamos
       vent = ventaRepo.save(vent);

        //Mapeo de salida
        VentaDTO ventaSalida = Mapper.toDTO(vent);

        return ventaSalida;

    }

    @Override
    public VentaDTO actualizar(Long id, VentaDTO ventaDTO) {
        //Buscar la venta
        Venta v = ventaRepo.findById(id).orElse(null);
        if (v == null) throw  new RuntimeException("Venta no encontrada");

        if (ventaDTO.getFecha()!=null){
            v.setFecha(ventaDTO.getFecha());
        }

        if (ventaDTO.getEstado()!= null){
            v.setEstado(ventaDTO.getEstado());
        }
        if (ventaDTO.getTotal()!= null){
            v.setTotal(ventaDTO.getTotal());
        }

        if (ventaDTO.getIdSucursal()!= null){
            Sucursal suc =sucursalRepo.findById(ventaDTO.getIdSucursal()).orElse(null);
            if (suc == null) throw  new RuntimeException("Sucursal no encontrado");
            v.setSucursal(suc);
        }

        ventaRepo.save(v);

        VentaDTO ventaSalida = Mapper.toDTO(v);

        return ventaSalida;
    }

    @Override
    public void eliminar(Long id) {
       Venta v = ventaRepo.findById(id).orElse(null);
       if (v == null) throw  new RuntimeException("Venta no encontrada");
       ventaRepo.delete(v);
    }
}
