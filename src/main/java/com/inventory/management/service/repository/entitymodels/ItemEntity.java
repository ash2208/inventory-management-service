package com.inventory.management.service.repository.entitymodels;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemEntity {
    private String itemId;
    private int quantity;
}
