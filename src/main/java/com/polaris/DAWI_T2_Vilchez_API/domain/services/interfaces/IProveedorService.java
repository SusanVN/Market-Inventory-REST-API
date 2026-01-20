package com.polaris.DAWI_T2_Vilchez_API.domain.services.interfaces;

import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProveedorResponse;

import java.util.List;

public interface IProveedorService {

    List<ProveedorResponse> listarProveedoresServices();
}