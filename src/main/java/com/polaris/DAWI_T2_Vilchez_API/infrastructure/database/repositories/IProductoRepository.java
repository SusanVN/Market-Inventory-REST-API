package com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.repositories;

import com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.dto.ProductoEntity;
import org.springframework.data.repository.CrudRepository;

public interface IProductoRepository extends CrudRepository<ProductoEntity, Long> {
}
