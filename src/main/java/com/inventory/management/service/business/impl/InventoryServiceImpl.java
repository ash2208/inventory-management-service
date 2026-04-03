package com.inventory.management.service.business.impl;

import com.inventory.management.service.business.InventoryService;
import com.inventory.management.service.business.mapper.InventoryMapper;
import com.inventory.management.service.controller.restmodels.request.CreateItemRequest;
import com.inventory.management.service.controller.restmodels.request.UpdateItemRequest;
import com.inventory.management.service.controller.restmodels.response.ItemResponse;
import com.inventory.management.service.repository.InventoryRepository;
import com.inventory.management.service.repository.entitymodels.ItemEntity;
import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository inventoryRepository;
    private final InventoryMapper inventoryMapper;

    public InventoryServiceImpl(InventoryRepository inventoryRepository, InventoryMapper inventoryMapper) {
        this.inventoryRepository = inventoryRepository;
        this.inventoryMapper = inventoryMapper;
    }

    @Override
    public ItemResponse getItem(String itemId) {
        ItemEntity item = inventoryRepository.findById(itemId);

        if (item == null) {
            throw new RuntimeException("Item not found: " + itemId);
        }

        return inventoryMapper.toResponse(item);
    }

    @Override
    public ItemResponse createItem(CreateItemRequest request) {

        ItemResponse item = new ItemResponse();
        item.setItemId(request.getItemId());
        item.setQuantity(request.getQuantity());
        item.setAvailable(request.getQuantity() > 0);

        inventoryRepository.save(inventoryMapper.toEntity(request));

        return item;
    }

    @Override
    public ItemResponse updateItem(String itemId, UpdateItemRequest request) {

        ItemEntity existing = inventoryRepository.findById(itemId);

        if (existing == null) {
            throw new RuntimeException("Item not found: " + itemId);
        }

        if (existing.getQuantity() < request.getQuantity()){
            throw new RuntimeException("Quantity not enough for item: " + itemId);
        }

        existing.setQuantity(existing.getQuantity() - request.getQuantity());

        inventoryRepository.save(existing);

        ItemResponse response = inventoryMapper.toResponse(existing);

        response.setQuantity(request.getQuantity());
        response.setAvailable(request.getQuantity() > 0);

        return response;
    }

    @Override
    public void deleteItem(String itemId) {

        ItemEntity existing = inventoryRepository.findById(itemId);

        if (existing == null) {
            throw new RuntimeException("Item not found: " + itemId);
        }

        inventoryRepository.delete(itemId);
    }
}
