package com.polaris.DAWI_T2_Vilchez_API.domain.services.implementation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProveedorResponse;
import com.polaris.DAWI_T2_Vilchez_API.domain.services.interfaces.IProveedorService;
import com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.dto.ProveedorEntity;
import com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.repositories.IProveedorRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProveedorServiceImplementation implements IProveedorService {

    private final IProveedorRepository proveedorRepository;
    private final ObjectMapper objectMapper;

    @Override
    public List<ProveedorResponse> listarProveedoresServices() {

        Iterable<ProveedorEntity> lista = proveedorRepository.findAll();
        List<ProveedorResponse> response = new ArrayList<>();

        for (ProveedorEntity proveedor : lista) {
            ProveedorResponse proveedorResponse =
                    objectMapper.convertValue(proveedor, ProveedorResponse.class);
            response.add(proveedorResponse);
        }

        return response;
    }
}