package com.polaris.DAWI_T2_Vilchez_API.application.usescases.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProveedorResponse {

    private Long id;
    private String nombreProveedor;
    private String direccion;
    private String apoderadoLegal;
}