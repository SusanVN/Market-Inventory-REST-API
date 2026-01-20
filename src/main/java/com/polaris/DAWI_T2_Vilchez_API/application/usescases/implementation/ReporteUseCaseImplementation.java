package com.polaris.DAWI_T2_Vilchez_API.application.usescases.implementation;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoPorProveedorResponse;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.interfaces.IReporteUseCase;
import com.polaris.DAWI_T2_Vilchez_API.domain.services.interfaces.IReporteService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ReporteUseCaseImplementation implements IReporteUseCase {

    private final IReporteService reporteService;

    @Override
    public List<ProductoPorProveedorResponse> listarProductosPorProveedor(Long proveedorId) {
        return reporteService.listarProductosPorProveedorServices(proveedorId);
    }
}