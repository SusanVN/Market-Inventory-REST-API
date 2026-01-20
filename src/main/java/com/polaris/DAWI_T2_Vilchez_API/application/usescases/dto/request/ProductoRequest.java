package com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRequest {


    @NotBlank(message = "El nombre del producto es requerido.")
    @Size(max = 100, message = "El nombre no debe exceder los 100 caracteres.")
    private String nombreProducto;


    @NotNull(message = "La cantidad es requerida.")
    @Min(value = 1, message = "La cantidad debe ser al menos 1.")
    private Integer cantidad;


    @NotNull(message = "El precio unitario es requerido.")
    @DecimalMin(value = "0.01", message = "El precio debe ser positivo.")
    private BigDecimal precioUnitario;


    @NotNull(message = "El ID del proveedor es requerido.")
    @Positive(message = "El ID del proveedor debe ser un número positivo.")
    private Integer proveedorId;
}
