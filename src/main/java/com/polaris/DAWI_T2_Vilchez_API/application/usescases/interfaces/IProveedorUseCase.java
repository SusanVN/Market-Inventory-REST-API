package com.polaris.DAWI_T2_Vilchez_API.application.usescases.interfaces;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProveedorResponse;

import java.util.List;

public interface IProveedorUseCase {

    List<ProveedorResponse> listarProveedores();
}
