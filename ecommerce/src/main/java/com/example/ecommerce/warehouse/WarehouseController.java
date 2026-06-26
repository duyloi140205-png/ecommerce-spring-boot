package com.example.ecommerce.warehouse;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    // GET /api/warehouses - Lấy tất cả
    @GetMapping
    public ResponseEntity<List<Warehouse>> getAll() {
        return ResponseEntity.ok(warehouseService.getAll());
    }

    // GET /api/warehouses/{id} - Lấy 1 theo id
    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(warehouseService.getById(id));
    }

    // POST /api/warehouses - Tạo mới
    @PostMapping
    public ResponseEntity<Warehouse> create(@RequestBody Warehouse warehouse) {
        return ResponseEntity.status(201).body(warehouseService.create(warehouse));
    }

    // PUT /api/warehouses/{id} - Cập nhật
    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> update(@PathVariable Long id,
                                            @RequestBody Warehouse warehouse) {
        return ResponseEntity.ok(warehouseService.update(id, warehouse));
    }

    // DELETE /api/warehouses/{id} - Xóa (soft delete)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        warehouseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
