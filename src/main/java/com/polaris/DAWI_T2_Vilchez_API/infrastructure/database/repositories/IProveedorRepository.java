package com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.repositories;

import com.polaris.DAWI_T2_Vilchez_API.infrastructure.database.dto.ProveedorEntity;
import org.springframework.data.repository.CrudRepository;

public interface IProveedorRepository extends CrudRepository<ProveedorEntity, Long> {
}
