package com.bookmark.repository;

import com.bookmark.entity.RecycleBin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface RecycleBinRepository extends JpaRepository<RecycleBin, Long> {
    List<RecycleBin> findByUserId(Long userId);
    
    @Query("SELECT r FROM RecycleBin r WHERE r.deletedAt < :threshold")
    List<RecycleBin> findExpired(@Param("threshold") LocalDateTime threshold);
}
