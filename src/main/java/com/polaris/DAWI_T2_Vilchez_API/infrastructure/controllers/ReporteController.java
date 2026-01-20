package com.polaris.DAWI_T2_Vilchez_API.infrastructure.controllers;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoPorProveedorResponse;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.interfaces.IReporteUseCase;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reporte")
@RequiredArgsConstructor
public class ReporteController {

    private final IReporteUseCase reporteUseCase;

    @GetMapping("/productos-por-proveedor/{id}")
    public ResponseEntity<List<ProductoPorProveedorResponse>> listarPorProveedor(@PathVariable Long id) {

        List<ProductoPorProveedorResponse> response =
                reporteUseCase.listarProductosPorProveedor(id);

        return ResponseEntity.ok(response); // 200 OK
    }
}