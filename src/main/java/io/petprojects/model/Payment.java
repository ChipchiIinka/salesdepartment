package io.petprojects.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "payment")
@Getter
@Setter
@NoArgsConstructor
public class Payment {
    @Id
    @Column(name = "payment_id")
    private Integer paymentId;
    private java.sql.Date paymentDate;
    private Integer payerId;
    private Integer shipmentId;
    private Double amount;
    private String checkPicturePath;
}
