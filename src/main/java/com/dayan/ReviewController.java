package com.dayan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepository;

    // GET /api/reviews/approved — одобренные отзывы для главной страницы
    @GetMapping("/approved")
    public List<Review> getApproved() {
        return reviewRepository.findByApprovedTrue();
    }

    // GET /api/reviews/all — все отзывы для админа
    @GetMapping("/all")
    public List<Review> getAll() {
        return reviewRepository.findAll();
    }

    // POST /api/reviews/add — добавить отзыв (от гостя)
    @PostMapping("/add")
    public ResponseEntity<String> addReview(@RequestBody Review review) {
        review.setApproved(false); // по умолчанию не одобрен
        reviewRepository.save(review);
        return ResponseEntity.ok("✅ Отзыв отправлен на модерацию!");
    }

    // POST /api/reviews/approve/{id} — одобрить отзыв (админ)
    @PostMapping("/approve/{id}")
    public ResponseEntity<String> approveReview(@PathVariable Long id) {
        return reviewRepository.findById(id).map(review -> {
            review.setApproved(true);
            reviewRepository.save(review);
            return ResponseEntity.ok("✅ Отзыв одобрен!");
        }).orElse(ResponseEntity.status(404).body("❌ Отзыв не найден"));
    }

    // DELETE /api/reviews/{id} — удалить отзыв (админ)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReview(@PathVariable Long id) {
        if (reviewRepository.existsById(id)) {
            reviewRepository.deleteById(id);
            return ResponseEntity.ok("✅ Отзыв удалён");
        }
        return ResponseEntity.status(404).body("❌ Отзыв не найден");
    }
}
