package com.inventory.management.service.business;

import com.inventory.management.service.controller.restmodels.request.CreateItemRequest;
import com.inventory.management.service.controller.restmodels.request.UpdateItemRequest;
import com.inventory.management.service.controller.restmodels.response.ItemResponse;

public interface InventoryService {
    ItemResponse getItem(String itemId);

    ItemResponse createItem(CreateItemRequest request);

    ItemResponse updateItem(String itemId, UpdateItemRequest request);

    void deleteItem(String itemId);
}
