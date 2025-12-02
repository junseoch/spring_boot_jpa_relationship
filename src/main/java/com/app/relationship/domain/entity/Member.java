package com.app.relationship.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "TBL_MEMBER")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true) // ID값만 넣어줌
@SequenceGenerator(
        name = "SEQ_MEMBER_GENERATOR",
        sequenceName = "SEQ_MEMBER",
        allocationSize = 1
)
public class Member {

    @Id
    @GeneratedValue(generator = "SEQ_MEMBER_GENERATOR") // 시퀀스로 증가
    @EqualsAndHashCode.Include
    private Long id;
    private String memberName;
    private String memberAddress;

    @OneToMany(mappedBy = "member") // order 테이블에 member 필드를 매핑한 것
    private List<Order> orders;

    {
        orders = new ArrayList<>();
    }

}
