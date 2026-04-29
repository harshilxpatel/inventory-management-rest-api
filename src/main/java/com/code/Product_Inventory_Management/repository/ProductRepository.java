package com.code.Product_Inventory_Management.repository;

import com.code.Product_Inventory_Management.entitie.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
