package com.inventory.management.service.controller;

import com.inventory.management.service.business.InventoryService;
import com.inventory.management.service.controller.restmodels.request.CreateItemRequest;
import com.inventory.management.service.controller.restmodels.request.UpdateItemRequest;
import com.inventory.management.service.controller.restmodels.response.ItemResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // GET Inventory
    @GetMapping("/{itemId}")
    public ResponseEntity<ItemResponse> getInventory(@PathVariable String itemId) {
        ItemResponse response = inventoryService.getItem(itemId);
        return ResponseEntity.ok(response);
    }

    // POST Create Item
    @PostMapping
    public ResponseEntity<ItemResponse> createItem(@RequestBody CreateItemRequest request) {
        ItemResponse response = inventoryService.createItem(request);
        return ResponseEntity.ok(response);
    }

    // PUT Update Item
    @PutMapping("/{itemId}")
    public ResponseEntity<ItemResponse> updateItem(
            @PathVariable String itemId,
            @RequestBody UpdateItemRequest request) {

        ItemResponse response = inventoryService.updateItem(itemId, request);
        return ResponseEntity.ok(response);
    }

    // DELETE Item
    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> deleteItem(@PathVariable String itemId) {
        inventoryService.deleteItem(itemId);
        return ResponseEntity.noContent().build();
    }
}
