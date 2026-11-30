package com.aplicativo_inversiones_valderrama_sas.controller;

import com.aplicativo_inversiones_valderrama_sas.model.CatalogoRepuestoDTO;
import com.aplicativo_inversiones_valderrama_sas.model.InventarioUbicacionDTO;
import com.aplicativo_inversiones_valderrama_sas.model.MovimientoDiaDetalleDTO;
import com.aplicativo_inversiones_valderrama_sas.model.PrecioLoteRepuestoDTO;
import com.aplicativo_inversiones_valderrama_sas.repository.ReporteRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/reportes")
public class ReporteController {

    private final ReporteRepository reporteRepository;

    public ReporteController(ReporteRepository reporteRepository) {
        this.reporteRepository = reporteRepository;
    }

    @GetMapping("/catalogo-repuestos")
    public List<CatalogoRepuestoDTO> catalogoRepuestos() {
        return reporteRepository.obtenerCatalogoRepuestos();
    }

    @GetMapping("/inventario-ubicaciones")
    public List<InventarioUbicacionDTO> inventarioUbicaciones() {
        return reporteRepository.obtenerInventarioUbicaciones();
    }

    @GetMapping("/movimientos-dia")
    public List<MovimientoDiaDetalleDTO> movimientosDia() {
        return reporteRepository.obtenerMovimientosDia();
    }

    @GetMapping("/precios-lotes")
    public List<PrecioLoteRepuestoDTO> preciosLotes() {
        return reporteRepository.obtenerPreciosLotes();
    }

    @GetMapping("/proveedores-con-compras")
    public List<java.util.Map<String, Object>> proveedoresConCompras() {
        return reporteRepository.obtenerProveedoresConCompras();
    }

    @GetMapping("/movimientos-por-lote")
    public List<java.util.Map<String, Object>> movimientosPorLote() {
        return reporteRepository.obtenerMovimientosPorLote();
    }

    @GetMapping("/comparativa-precios-promedio")
    public List<java.util.Map<String, Object>> comparativaPreciosPromedio() {
        return reporteRepository.obtenerComparativaPreciosPromedio();
    }
}