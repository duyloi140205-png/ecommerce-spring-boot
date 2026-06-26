package com.example.ecommerce.warehouse;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    // Lấy tất cả warehouse
    public List<Warehouse> getAll() {
        return warehouseRepository.findAll();
    }

    // Lấy 1 warehouse theo id
    public Warehouse getById(Long id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found"));
    }

    // Tạo mới warehouse
    public Warehouse create(Warehouse warehouse) {
        return warehouseRepository.save(warehouse);
    }

    // Cập nhật warehouse
    public Warehouse update(Long id, Warehouse updated) {
        Warehouse existing = getById(id);
        existing.setName(updated.getName());
        existing.setCode(updated.getCode());
        existing.setProvince(updated.getProvince());
        existing.setDistrict(updated.getDistrict());
        existing.setAddress(updated.getAddress());
        existing.setPhone(updated.getPhone());
        existing.setIsActive(updated.getIsActive());
        return warehouseRepository.save(existing);
    }

    // Xóa warehouse (soft delete)
    public void delete(Long id) {
        Warehouse existing = getById(id);
        existing.setIsActive(false);
        warehouseRepository.save(existing);
    }
}
