package io.petprojects.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "product")
@Getter
@Setter
@NoArgsConstructor
public class Product {
    @Id
    private Integer productId;
    private String name;
    private Double price;
    private String description;
    private Integer categoryId;
    private String picturePath;
}
