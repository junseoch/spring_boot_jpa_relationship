package com.app.relationship.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "TBL_BOARD")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Board {

    @Id
    @GeneratedValue
    @EqualsAndHashCode.Include
    private Long id;
    private String boardTitle;
    private String boardContent;

    // Board는 N이며 User는 1이다. 따라서 관계는 해당 엔티티를 기준으로 하므로 ManyToOne이 된다.
    // 내가 Borad기 때문에 다쪽인 Many부터 씀
    @ManyToOne(cascade = CascadeType.REMOVE) // 위험해서 잘 안 씀

    @JoinColumn(name = "USER_ID")  // 컬럼의 이름 지정해줘야 함
    private User user;

}
