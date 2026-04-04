package com.bookmark.repository;

import com.bookmark.entity.Share;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShareRepository extends JpaRepository<Share, Long> {
    List<Share> findByUserId(Long userId);
    Share findByShareCode(String shareCode);
}
