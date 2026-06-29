package com.example.ecommerce.warehouse;

import com.example.ecommerce.warehouse.dto.WarehouseRequest;
import com.example.ecommerce.warehouse.dto.WarehouseResponse;

public final class WarehouseMapper {

    private WarehouseMapper() {
    }

    public static Warehouse toEntity(WarehouseRequest request) {
        return Warehouse.builder()
                .name(request.getName())
                .code(request.getCode())
                .province(request.getProvince())
                .district(request.getDistrict())
                .address(request.getAddress())
                .phone(request.getPhone())
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();
    }

    public static WarehouseResponse toResponse(Warehouse warehouse) {
        return WarehouseResponse.builder()
                .id(warehouse.getId())
                .name(warehouse.getName())
                .code(warehouse.getCode())
                .province(warehouse.getProvince())
                .district(warehouse.getDistrict())
                .address(warehouse.getAddress())
                .phone(warehouse.getPhone())
                .isActive(warehouse.getIsActive())
                .build();
    }

    public static void updateEntity(Warehouse warehouse, WarehouseRequest request) {
        warehouse.setName(request.getName());
        warehouse.setCode(request.getCode());
        warehouse.setProvince(request.getProvince());
        warehouse.setDistrict(request.getDistrict());
        warehouse.setAddress(request.getAddress());
        warehouse.setPhone(request.getPhone());

        if (request.getIsActive() != null) {
            warehouse.setIsActive(request.getIsActive());
        }
    }
}
