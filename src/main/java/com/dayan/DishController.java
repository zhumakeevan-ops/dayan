package com.dayan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/dishes")
@CrossOrigin(origins = "*")
public class DishController {

    @Autowired
    private DishRepository dishRepository;

    // GET /api/dishes/list — получить все блюда (для menu.html)
    @GetMapping("/list")
    public List<Dish> getAllDishes() {
        return dishRepository.findAll();
    }

    // GET /api/dishes/list?category=Салаты — получить по категории
    @GetMapping("/by-category")
    public List<Dish> getByCategory(@RequestParam String category) {
        return dishRepository.findByCategory(category);
    }

    // POST /api/dishes/update-price — обновить цену (для admin.html)
    @PostMapping("/update-price")
    public ResponseEntity<String> updatePrice(
            @RequestParam String dishName,
            @RequestParam int newPrice) {

        int updated = dishRepository.updatePriceByName(dishName, newPrice);
        if (updated > 0) {
            return ResponseEntity.ok("✅ Цена обновлена: " + dishName + " → " + newPrice + " сом");
        } else {
            return ResponseEntity.status(404).body("❌ Блюдо не найдено: " + dishName);
        }
    }

    // POST /api/dishes/add — добавить новое блюдо
    @PostMapping("/add")
    public ResponseEntity<Dish> addDish(@RequestBody Dish dish) {
        Dish saved = dishRepository.save(dish);
        return ResponseEntity.ok(saved);
    }

    // DELETE /api/dishes/{id} — удалить блюдо
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDish(@PathVariable Long id) {
        if (dishRepository.existsById(id)) {
            dishRepository.deleteById(id);
            return ResponseEntity.ok("✅ Блюдо удалено");
        }
        return ResponseEntity.status(404).body("❌ Блюдо не найдено");
    }
}