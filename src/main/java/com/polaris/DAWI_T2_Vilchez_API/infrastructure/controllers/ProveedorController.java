package com.polaris.DAWI_T2_Vilchez_API.infrastructure.controllers;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProveedorResponse;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.interfaces.IProveedorUseCase;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proveedor")
@RequiredArgsConstructor
public class ProveedorController {

    private final IProveedorUseCase proveedorUseCase;

    // LISTAR
    @GetMapping("/list")
    public ResponseEntity<List<ProveedorResponse>> listarProveedores() {
        return ResponseEntity.ok(proveedorUseCase.listarProveedores());
    }
}