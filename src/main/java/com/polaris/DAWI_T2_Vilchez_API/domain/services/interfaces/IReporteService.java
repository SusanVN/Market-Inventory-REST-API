package com.polaris.DAWI_T2_Vilchez_API.domain.services.interfaces;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoPorProveedorResponse;

import java.util.List;

public interface IReporteService {
    List<ProductoPorProveedorResponse> listarProductosPorProveedorServices(Long proveedorId);
}