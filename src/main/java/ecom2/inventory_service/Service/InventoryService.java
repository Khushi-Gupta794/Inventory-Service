package ecom2.inventory_service.Service;

import ecom2.inventory_service.Entity.InventoryEntity;
import ecom2.inventory_service.Repo.InventoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    @Autowired
    private InventoryRepo inventoryRepo;
    public boolean inStock(Long productId, int quantity){
        InventoryEntity inven = inventoryRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found in inventory"));
     if(inven.getAvailableStock() < quantity) {
            return false;
     }
      inven.setAvailableStock(inven.getAvailableStock() - quantity);
      inventoryRepo.save(inven);
      return true;
    }

    public String createInventory(InventoryEntity inventoryEntity){
         inventoryRepo.save(inventoryEntity);
         return "inventory created";
    }

}
