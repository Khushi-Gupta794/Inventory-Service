package ecom2.inventory_service.Repo;

import ecom2.inventory_service.Entity.InventoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

@Repository
public interface InventoryRepo extends JpaRepository<InventoryEntity, Long> {
}
