package com.restaurant.controller;

import com.restaurant.entity.Dish;
import com.restaurant.repository.DishRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dishes")
public class DishController {

    @Autowired
    private DishRepository dishRepository;

    // 获取所有菜品
    @GetMapping
    public List<Dish> getAllDishes() {
        return dishRepository.findAll();
    }

    // 根据ID获取菜品
    @GetMapping("/{id}")
    public ResponseEntity<Dish> getDishById(@PathVariable String id) {
        return dishRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 创建新菜品
    @PostMapping
    public Dish createDish(@RequestBody Dish dish) {
        return dishRepository.save(dish);
    }

    // 更新菜品
    @PutMapping("/{id}")
    public ResponseEntity<Dish> updateDish(@PathVariable String id, @RequestBody Dish dishDetails) {
        return dishRepository.findById(id)
                .map(dish -> {
                    dish.setDishName(dishDetails.getDishName());
                    dish.setDishCategory(dishDetails.getDishCategory());
                    dish.setPrice(dishDetails.getPrice());
                    dish.setCostPrice(dishDetails.getCostPrice());
                    return ResponseEntity.ok(dishRepository.save(dish));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 删除菜品
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDish(@PathVariable String id) {
        return dishRepository.findById(id)
                .map(dish -> {
                    dishRepository.delete(dish);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

