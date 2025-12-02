package com.app.relationship.domain.id;

// 복합키를 위한 식별자 클래스의 규칙
// 1. 반드시 기본 생성자가 있어야 한다.
// 2. 반드시 HashCode(), Equals()를 재정의 해야한다.
// 3. Serializable 인터페이스를 구현해야 한다. * 직렬화 마커 인터페이스
// 4. DBA는 복합키 관리를 필요로 하지만 개발자는 복잡한 조건으로 만들게 되므로 선호하지 않는다.

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class OrderId implements Serializable {

    // 컬럼이름에 id를 붙이면 안 됨
    private Long member;
    private Long product;

}
