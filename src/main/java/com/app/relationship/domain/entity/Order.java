package com.app.relationship.domain.entity;

import com.app.relationship.domain.id.OrderId;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "TBL_ORDER")
@Getter @Setter @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor @AllArgsConstructor

@SequenceGenerator(
        name = "SEQ_ORDER_GENERATOR",
        sequenceName = "SEQ_ORDER"
)
public class Order {
    @Id @EqualsAndHashCode.Include
    @GeneratedValue(generator = "SEQ_ORDER_GENERATOR")
    private Long id;
    private Integer amount;

    // FK키 연결
    @ManyToOne @JoinColumn(name = "MEMBER_ID")
    @ToString.Exclude
    private Member member;

    @ManyToOne @JoinColumn(name = "PRODUCT_ID")
    @ToString.Exclude
    private Product product;

}
