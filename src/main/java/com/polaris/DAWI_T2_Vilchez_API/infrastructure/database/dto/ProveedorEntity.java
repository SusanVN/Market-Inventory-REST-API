package com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "proveedores")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class ProveedorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_proveedor")
    private String nombreProveedor;

    @Column(name = "direccion")
    private String direccion;

    @Column(name = "apoderado_legal")
    private String apoderadoLegal;

}
