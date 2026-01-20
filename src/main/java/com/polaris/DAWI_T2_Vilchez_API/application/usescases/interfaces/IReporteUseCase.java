package com.polaris.DAWI_T2_Vilchez_API.application.usescases.interfaces;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoPorProveedorResponse;
import java.util.List;

public interface IReporteUseCase {
    List<ProductoPorProveedorResponse> listarProductosPorProveedor(Long proveedorId);
}