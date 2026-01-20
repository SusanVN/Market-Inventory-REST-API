package com.polaris.DAWI_T2_Vilchez_API.application.usescases.implementation;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.request.ProductoRequest;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoResponse;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.interfaces.IProductoUseCase;
import com.polaris.DAWI_T2_Vilchez_API.domain.services.interfaces.IProductoService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductoUseCaseImplementation implements IProductoUseCase {

    private final IProductoService productoService;

    @Override
    public List<ProductoResponse> listarProductos() {
        return productoService.listarProductosServices();
    }

    @Override
    public ProductoResponse agregarProducto(ProductoRequest request) {
        return productoService.agregarProductoServices(request);
    }

    @Override
    public void eliminarProducto(Long id) {
        productoService.eliminarProductoServices(id);
    }
}