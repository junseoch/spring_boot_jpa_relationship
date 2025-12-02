package com.app.relationship.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "TBL_USER")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(exclude = {"boards"})  // boards에 ToString 시키지마
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User {

    @GeneratedValue
    @Id @EqualsAndHashCode.Include
    private Long id;
    private String userEmail;
    private String userPassword;
    private String userName;
    private Integer userAge;


    // 조인
    // User가 FK를 갖고 있다면(추천하지 않음)
    // Board가 User의 USER_ID를 참조할 때
    @OneToMany
    @JoinColumn(name = "USER_ID")
    private List<Board> boards;

    {
        boards = new ArrayList<>();
    }



}
