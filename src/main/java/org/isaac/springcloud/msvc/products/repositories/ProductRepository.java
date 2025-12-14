package org.isaac.springcloud.msvc.products.repositories;

import org.isaac.springcloud.msvc.products.entities.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Long> {
}
