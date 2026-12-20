package com.lifelink.lifelink.repository;
import com.lifelink.lifelink.entity.BloodInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface BloodInventoryRepository extends JpaRepository<BloodInventory,Long> {
 Optional<BloodInventory> findByBloodGroup(String bloodGroup);
}
