package com.example.demo.model.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.demo.model.domain.Post;
import com.example.demo.model.domain.Member;
import java.util.Optional;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;

@Repository // 게시글리포지토리: save, findAll, findById, delete 는이미있다
public interface PostRepository extends JpaRepository<Post, Long> {

    // [10주차] 단계2 : 제목또는내용에검색어가들어간글(JPQL)
@Query("SELECT p FROM Post p WHERE p.title LIKE %:keyword% OR p.content LIKE %:keyword%")
Page<Post> search(@Param("keyword") String keyword, Pageable pageable);

boolean existsByAuthor(Member author); // 이 회원이 쓴 글이 있는지

// [13주차] 단계3 : 비관적잠금= SELECT ... FOR UPDATE (먼저잡은트랜잭션이끝날때까지다른트랜잭션은기다린다)
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("SELECT p FROM Post p WHERE p.id = :id")
Optional<Post> findByIdForUpdate(@Param("id") Long id);
}                                                                                                                                            