package com.example.viana.PruebaTecSupermercado.controller;

import com.example.viana.PruebaTecSupermercado.dto.VentaDTO;
import com.example.viana.PruebaTecSupermercado.service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired(required=true)
    private IVentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaDTO>> traerVentas() {
        return ResponseEntity.ok(ventaService.traerVentas());
    }
    /**
     * Crear un venta usando directamente VentaDTO en la request(opcion simple, sin request separado).
     * se espera que el DTO la informacion
     */

    @PostMapping
    public  ResponseEntity<VentaDTO> create(@RequestBody VentaDTO dto){
        VentaDTO created = ventaService.crearVenta(dto);
        return ResponseEntity.created(URI.create("/api/ventas" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public VentaDTO actualizar(@PathVariable Long id,@RequestBody VentaDTO dto){
        //Actualizar fecha, estado, idSucursal, total y realizar el detalle

        return ventaService.actualizar(id,dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        ventaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
