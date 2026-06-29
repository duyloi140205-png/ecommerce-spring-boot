package com.example.ecommerce.warehouse.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WarehouseResponse {

    private Long id;
    private String name;
    private String code;
    private String province;
    private String district;
    private String address;
    private String phone;
    private Boolean isActive;
}
