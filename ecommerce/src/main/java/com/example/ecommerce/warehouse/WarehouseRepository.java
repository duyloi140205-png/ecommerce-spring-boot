package com.example.ecommerce.warehouse;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
    // JpaRepository tự có sẵn: findAll, findById, save, deleteById
    // Không cần viết gì thêm
}
