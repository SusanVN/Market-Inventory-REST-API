package com.polaris.DAWI_T2_Vilchez_API.application.usescases.interfaces;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.request.ProductoRequest;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoResponse;

import java.util.List;

public interface IProductoUseCase {

    List<ProductoResponse> listarProductos();

    ProductoResponse agregarProducto(ProductoRequest request);

    void eliminarProducto(Long id);

}
