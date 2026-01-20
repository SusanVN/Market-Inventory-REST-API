package com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "productos")

public class ProductoEntity {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "nombre_producto")
        private String nombreProducto;

        @Column(name = "cantidad")
        private Integer cantidad;

        @Column(name = "precio_unitario")
        private BigDecimal precioUnitario;

        // Relación Many-to-One - Un producto tiene un proveedor.
        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "proveedor_id") // Mapea a la FK proveedor_id
        private ProveedorEntity proveedor;
}
