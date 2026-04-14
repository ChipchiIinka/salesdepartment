package io.petprojects.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "shipment_item")
@IdClass(ShipmentItemId.class)
@Getter
@Setter
@NoArgsConstructor
public class ShipmentItem {
    @Id
    private Integer shipment_id;
    @Id
    private Integer product_id;
    private Integer quantity;
    private Double price;
    private Double sum;
}
