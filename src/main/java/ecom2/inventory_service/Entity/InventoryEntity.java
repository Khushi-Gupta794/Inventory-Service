package ecom2.inventory_service.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class InventoryEntity {

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getAvailableStock() {
        return availableStock;
    }

    public void setAvailableStock(int availableStock) {
        this.availableStock = availableStock;
    }

    @Id
    private Long productId;

    private int availableStock;

}
