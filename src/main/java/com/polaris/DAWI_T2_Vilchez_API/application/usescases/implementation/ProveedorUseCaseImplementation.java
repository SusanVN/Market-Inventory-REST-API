package com.polaris.DAWI_T2_Vilchez_API.application.usescases.implementation;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProveedorResponse;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.interfaces.IProveedorUseCase;
import com.polaris.DAWI_T2_Vilchez_API.domain.services.interfaces.IProveedorService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProveedorUseCaseImplementation implements IProveedorUseCase {

    private final IProveedorService proveedorService;

    @Override
    public List<ProveedorResponse> listarProveedores() {
        return proveedorService.listarProveedoresServices();
    }
}