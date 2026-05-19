package com.dayan;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    // Только одобренные отзывы для сайта
    List<Review> findByApprovedTrue();
    // Все неодобренные для админа
    List<Review> findByApprovedFalse();
}
