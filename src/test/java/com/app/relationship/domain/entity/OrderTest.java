package com.app.relationship.domain.entity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.CollectionTypeRegistration;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@Transactional
@SpringBootTest
@Slf4j
@Commit
class OrderTest {

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    public void productTest() {

        Member member = new Member();
        member.setMemberName("홍길동");
        member.setMemberAddress("서울시 동남구");
        entityManager.persist(member);

        Product product = new Product();
        product.setProductName("모자");
        product.setProductPrice(1000);
        entityManager.persist(product);

    }

    @Test
    public void orderTest() {
        Member foundMember = entityManager.find(Member.class, 1);
        Product foundProduct = entityManager.find(Product.class, 1);

        log.info("foundMember={}, foundProduct={}", foundMember.getId(), foundProduct.getId());

        Order order = new Order();
        order.setAmount(2);
        order.setMember(foundMember);

        order.setProduct(foundProduct);
        entityManager.persist(order);

    }


    // 1. 1번 주문의 주문자 정보와, 주문 상품의 전체 조회(toString)
    // toString 붙였을 때 발생하는 순환참조도 해결
    @Test
    public void orderTest2() {
        Order order = entityManager.find(Order.class, 1);
        log.info("foundMember: {}", order);
    }


    // 2. 1번 주문의 주문자와 주문 상품, 주문된 총 가격 조회
    // JPQL 써서 조인해야 함

    String query = "SELECT o FROM Order o JOIN o.member JOIN o.product WHERE o.id = :id";
    Order order = entityManager
            .createQuery(query, Order.class)
            .setParameter("id", 1)
            .getSingleResult();



}