package com.example.ecommerce.warehouse.dto;

import lombok.Data;

@Data
public class WarehouseRequest {

    private String name;
    private String code;
    private String province;
    private String district;
    private String address;
    private String phone;
    private Boolean isActive;
}
