package com.app.relationship.domain.entity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@Transactional
@Commit
@Slf4j

class UserTest {

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    public void saveTest(){

        User user = new User();
        user.setUserEmail("test1234@gmail.com");
        user.setUserName("홍길동");
        user.setUserPassword("1234");
        user.setUserAge(20);

        Board board1 = new Board();
        board1.setBoardTitle("Hello JPA");
        board1.setBoardContent("JPA N : 1 관계 매핑");
        board1.setUser(user);

        Board board2 = new Board();
        board2.setBoardTitle("유저가 존재해야 게시글을 쓸 수 있다");
        board2.setBoardContent("참조 순환 발생 여부 확인");
        board2.setUser(user);

        // 유저를 영속상태로 먼저 만들어야 게시글을 쓸 수 있다. ⭐
        entityManager.persist(user);
        entityManager.persist(board1);
        entityManager.persist(board2);
    }

//  Board 객체에 사용자 조회
    @Test
    public void findTest(){
        Board board = entityManager.find(Board.class, 1L);
        log.info(board.toString());

        // 게시글 작성자 이름 조회 (그래프 탐색)
        log.info(board.getUser().getUserName());
    }

//    홍길동이라는 이름을 가진 사용자가 작성한 모든 게시글 조회
//    JPQL

    @Test
    public void findAllTest(){
        String query = "SELECT b FROM Board b JOIN b.user u WHERE u.userName = :userName";
        List<Board> boards = entityManager
                .createQuery(query, Board.class)
                .setParameter("userName", "홍길동")
                .getResultList();

        boards.stream().map(Board::toString).forEach(log::info);

    }

    // 작성자의 이름을 김길동으로 변경하고 게시글 2번째 글 조회
    @Test
    public void updateTest(){

        User foundUser = entityManager.find(User.class, 1L);
        foundUser.setUserName("김길동");
//        Board board = entityManager.find(Board.class, 2L);
        log.info("{}", entityManager.find(User.class, 2L));

    }

    // 업데이트 된 게시글을 김길동이 작성한 글을 조회
    @Test
    public void findTest2(){
        String query = "SELECT b FROM Board b JOIN b.user u WHERE u.userName = :userName";
        List<Board> resultList = entityManager
                .createQuery(query, Board.class)
                .setParameter("userName","김길동")
                .getResultList();

        log.info("{}", resultList);

    }

    @Test
    public void removeTest(){
        User foundUser = entityManager.find(User.class, 1L);
        entityManager.remove(foundUser);
    }

    @Test
    public void findTest3(){
        User user = entityManager.find(User.class, 1L);
        log.info("user : {}", user);
        user.getBoards().stream().map(Board::toString).forEach(log::info);
    }


}