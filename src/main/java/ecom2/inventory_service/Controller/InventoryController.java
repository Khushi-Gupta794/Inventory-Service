package ecom2.inventory_service.Controller;

import ecom2.inventory_service.Entity.InventoryEntity;
import ecom2.inventory_service.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/check")
    public boolean checkStock(@RequestParam Long productId, @RequestParam int quantity){
        return inventoryService.inStock(productId, quantity);
    }

    @PostMapping("/create")
    public String createInventory(@RequestBody InventoryEntity inventoryEntity) {
       return inventoryService.createInventory(inventoryEntity);
    }
}
