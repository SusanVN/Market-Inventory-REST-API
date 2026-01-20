package com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponse {

    private Long id;
    private String nombreProducto;
    private Integer cantidad;
    private BigDecimal precioUnitario;

    // Información del Proveedor (datos de la relación)
    private Long proveedorId;
    private String nombreProveedor;
    private String direccionProveedor;
    private String apoderadoLegal;
}