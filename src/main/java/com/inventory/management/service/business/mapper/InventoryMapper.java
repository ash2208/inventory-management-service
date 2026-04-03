package com.inventory.management.service.business.mapper;

import com.inventory.management.service.controller.restmodels.request.CreateItemRequest;
import com.inventory.management.service.controller.restmodels.request.UpdateItemRequest;
import com.inventory.management.service.controller.restmodels.response.ItemResponse;
import com.inventory.management.service.repository.entitymodels.ItemEntity;
import org.springframework.stereotype.Component;

@Component
public class InventoryMapper {
    // DTO → Entity
    public ItemEntity toEntity(CreateItemRequest request) {
        if (request == null) return null;

        return new ItemEntity(
                request.getItemId(),
                request.getQuantity()
        );
    }

    // Update DTO → Existing Entity
    public void updateEntity(UpdateItemRequest request, ItemEntity entity) {
        if (request == null || entity == null) return;

        entity.setQuantity(request.getQuantity());
    }

    // Entity → Response DTO
    public ItemResponse toResponse(ItemEntity entity) {
        if (entity == null) return null;

        return new ItemResponse(
                entity.getItemId(),
                entity.getQuantity() > 0,
                entity.getQuantity()
        );
    }
}
