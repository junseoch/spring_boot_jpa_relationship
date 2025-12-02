package com.app.relationship.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TBL_PRODUCT")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@SequenceGenerator(
        name = "SEQ_PRODUCT_GENERATOR",
        sequenceName = "SEQ_PRODUCT"
)

public class Product {
    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(generator = "SEQ_PRODUCT_GENERATOR")
    private Long id;
    private String productName;
    private Integer productPrice;
    private Integer productStock;

    @OneToMany(mappedBy = "product")
    private List<Order> orders;

    {
        productPrice = 0;
        productStock = 999;
        orders = new ArrayList<>();
    }


}
