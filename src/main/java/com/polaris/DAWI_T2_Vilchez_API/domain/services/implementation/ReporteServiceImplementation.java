package com.polaris.DAWI_T2_Vilchez_API.domain.services.implementation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoPorProveedorResponse;
import com.polaris.DAWI_T2_Vilchez_API.domain.services.interfaces.IReporteService;
import com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.dto.ProductoEntity;
import com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.dto.ProveedorEntity;
import com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.repositories.IProductoRepository;
import com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.repositories.IProveedorRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteServiceImplementation implements IReporteService {

    private final IProductoRepository productoRepository;
    private final IProveedorRepository proveedorRepository;
    private final ObjectMapper objectMapper;

    @Override
    public List<ProductoPorProveedorResponse> listarProductosPorProveedorServices(Long proveedorId) {

        ProveedorEntity proveedor = proveedorRepository.findById(proveedorId)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado."));

        Iterable<ProductoEntity> productos = productoRepository.findAll();
        List<ProductoPorProveedorResponse> response = new ArrayList<>();

        for (ProductoEntity producto : productos) {
            if (producto.getProveedor().getId().equals(proveedorId)) {

                ProductoPorProveedorResponse dto =
                        objectMapper.convertValue(producto, ProductoPorProveedorResponse.class);

                dto.setProveedorId(proveedor.getId());
                dto.setNombreProveedor(proveedor.getNombreProveedor());
                dto.setDireccionProveedor(proveedor.getDireccion());
                dto.setApoderadoLegal(proveedor.getApoderadoLegal());

                response.add(dto);
            }
        }

        return response;
    }
}