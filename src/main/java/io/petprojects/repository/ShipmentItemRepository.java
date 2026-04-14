package io.petprojects.repository;

import io.petprojects.model.ShipmentItem;
import io.petprojects.model.ShipmentItemId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipmentItemRepository extends JpaRepository<ShipmentItem, ShipmentItemId> {

}
