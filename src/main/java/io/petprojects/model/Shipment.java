package io.petprojects.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "shipment")
@Getter
@Setter
@NoArgsConstructor
public class Shipment {
    @Id
    @Column(name = "shipment_id")
    private Integer shipmentId;
    private java.sql.Date shipmentDate;
    private Integer clientId;
    private Double totalAmount;
    private Boolean isPaid;
}
