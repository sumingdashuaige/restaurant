package com.restaurant.controller;

import com.restaurant.entity.RestaurantTable;
import com.restaurant.repository.TableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tables")
public class TableController {

    @Autowired
    private TableRepository tableRepository;

    // 获取所有餐桌
    @GetMapping
    public List<RestaurantTable> getAllTables() {
        return tableRepository.findAll();
    }

    // 根据ID获取餐桌
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantTable> getTableById(@PathVariable String id) {
        return tableRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 创建新餐桌
    @PostMapping
    public RestaurantTable createTable(@RequestBody RestaurantTable table) {
        return tableRepository.save(table);
    }

    // 更新餐桌
    @PutMapping("/{id}")
    public ResponseEntity<RestaurantTable> updateTable(@PathVariable String id, @RequestBody RestaurantTable tableDetails) {
        return tableRepository.findById(id)
                .map(table -> {
                    table.setUsageStatus(tableDetails.getUsageStatus());
                    table.setTableType(tableDetails.getTableType());
                    return ResponseEntity.ok(tableRepository.save(table));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 删除餐桌
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTable(@PathVariable String id) {
        return tableRepository.findById(id)
                .map(table -> {
                    tableRepository.delete(table);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

