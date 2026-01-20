package com.polaris.DAWI_T2_Vilchez_API.infrastructure.controllers;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.request.ProductoRequest;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoResponse;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.interfaces.IProductoUseCase;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/producto")
@RequiredArgsConstructor
public class ProductoController {

    private final IProductoUseCase productoUseCase;


    @GetMapping("/list")
    public ResponseEntity<List<ProductoResponse>> listarProductos() {
        return ResponseEntity.ok(productoUseCase.listarProductos());
    }


    @PostMapping("/save")
    public ResponseEntity<ProductoResponse> agregarProducto(@RequestBody ProductoRequest request) {
        ProductoResponse response = productoUseCase.agregarProducto(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED); // 201 Created
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoUseCase.eliminarProducto(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204
    }
}