package com.polaris.DAWI_T2_Vilchez_API.domain.services.interfaces;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.request.ProductoRequest;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoResponse;

import java.util.List;

public interface IProductoService {

    List<ProductoResponse> listarProductosServices();

    ProductoResponse agregarProductoServices(ProductoRequest request);

    void eliminarProductoServices(Long id);
}