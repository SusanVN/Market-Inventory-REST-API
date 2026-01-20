package com.polaris.DAWI_T2_Vilchez_API.domain.services.implementation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.request.ProductoRequest;
import com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response.ProductoResponse;
import com.polaris.DAWI_T2_Vilchez_API.domain.services.interfaces.IProductoService;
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
public class ProductoServiceImplementation implements IProductoService {

    private final IProductoRepository productoRepository;
    private final IProveedorRepository proveedorRepository;
    private final ObjectMapper objectMapper;

    @Override
    public List<ProductoResponse> listarProductosServices() {

        // Para obtener todos los productos
        Iterable<ProductoEntity> lista = productoRepository.findAll();
        List<ProductoResponse> response = new ArrayList<>();

        // Iterar sobre los productos
        for (ProductoEntity producto : lista) {

            // Construyendo dto por producto
            ProductoResponse productoResponse = new ProductoResponse();

            // Asignar los valores del producto al DTO
            productoResponse.setId(producto.getId());
            productoResponse.setNombreProducto(producto.getNombreProducto());
            productoResponse.setCantidad(producto.getCantidad());
            productoResponse.setPrecioUnitario(producto.getPrecioUnitario());

            // Obtener el proveedor asociado
            ProveedorEntity proveedor = producto.getProveedor();

            // Asignar los valores del proveedor al DTO
            productoResponse.setProveedorId(proveedor.getId());
            productoResponse.setNombreProveedor(proveedor.getNombreProveedor());
            productoResponse.setDireccionProveedor(proveedor.getDireccion());
            productoResponse.setApoderadoLegal(proveedor.getApoderadoLegal());

            // Agregando el producto al listado de respuestas
            response.add(productoResponse);
        }

        // Retornar la lista de productos con los datos del proveedor
        return response;
    }

    @Override
    public ProductoResponse agregarProductoServices(ProductoRequest request) {

        ProveedorEntity proveedor = proveedorRepository.findById(request.getProveedorId().longValue())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado."));

        ProductoEntity producto = new ProductoEntity();
        producto.setNombreProducto(request.getNombreProducto());
        producto.setCantidad(request.getCantidad());
        producto.setPrecioUnitario(request.getPrecioUnitario());
        producto.setProveedor(proveedor);

        ProductoEntity guardado = productoRepository.save(producto);

        ProductoResponse response = objectMapper.convertValue(guardado, ProductoResponse.class);
        response.setProveedorId(proveedor.getId());
        response.setNombreProveedor(proveedor.getNombreProveedor());
        response.setDireccionProveedor(proveedor.getDireccion());
        response.setApoderadoLegal(proveedor.getApoderadoLegal());

        return response;
    }

    @Override
    public void eliminarProductoServices(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado.");
        }
        productoRepository.deleteById(id);
    }
}