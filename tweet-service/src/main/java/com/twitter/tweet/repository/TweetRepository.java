package com.twitter.tweet.repository;

import com.twitter.tweet.entity.Tweet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TweetRepository extends JpaRepository<Tweet, Long> {

    Page<Tweet> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    List<Tweet> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    @Query("SELECT t FROM Tweet t WHERE LOWER(t.content) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Tweet> searchByContent(String keyword, Pageable pageable);
}
