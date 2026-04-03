package com.inventory.management.service.repository.impl;

import com.inventory.management.service.repository.InventoryRepository;
import com.inventory.management.service.repository.entitymodels.ItemEntity;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class InventoryRepositoryImpl implements InventoryRepository {
    private final Map<String, ItemEntity> inventory = new HashMap<>();

    @Override
    public ItemEntity findById(String itemId) {
        return inventory.get(itemId);
    }

    @Override
    public void save(ItemEntity item) {
        inventory.put(item.getItemId(), item);
    }

    @Override
    public void delete(String itemId) {
        inventory.remove(itemId);
    }
}
