package com.inventory.management.service.repository;

import com.inventory.management.service.repository.entitymodels.ItemEntity;

public interface InventoryRepository {

    ItemEntity findById(String itemId);

    void save(ItemEntity item);

    void delete(String itemId);
}
