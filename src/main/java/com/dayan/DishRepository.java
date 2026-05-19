package com.dayan;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
public interface DishRepository extends JpaRepository<Dish, Long> {

    List<Dish> findByCategory(String category);

    @Modifying
    @Transactional
    @Query("UPDATE Dish d SET d.price = :price WHERE d.name = :name")
    int updatePriceByName(@Param("name") String name, @Param("price") int price);
}