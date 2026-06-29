package com.example.ecommerce.warehouse;

import com.example.ecommerce.warehouse.dto.WarehouseRequest;
import com.example.ecommerce.warehouse.dto.WarehouseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public List<WarehouseResponse> getAll() {
        return warehouseRepository.findAll()
                .stream()
                .map(WarehouseMapper::toResponse)
                .toList();
    }

    public Warehouse getById(Long id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found"));
    }

    public WarehouseResponse getResponseById(Long id) {
        return WarehouseMapper.toResponse(getById(id));
    }

    public WarehouseResponse create(WarehouseRequest request) {
        Warehouse warehouse = WarehouseMapper.toEntity(request);
        Warehouse saved = warehouseRepository.save(warehouse);
        return WarehouseMapper.toResponse(saved);
    }

    public WarehouseResponse update(Long id, WarehouseRequest request) {
        Warehouse existing = getById(id);
        WarehouseMapper.updateEntity(existing, request);
        Warehouse saved = warehouseRepository.save(existing);
        return WarehouseMapper.toResponse(saved);
    }

    public void delete(Long id) {
        Warehouse existing = getById(id);
        existing.setIsActive(false);
        warehouseRepository.save(existing);
    }
}
