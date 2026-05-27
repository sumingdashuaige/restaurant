package com.restaurant.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "dish")
public class Dish {
    @Id
    @Column(name = "DishID", length = 6)
    private String dishId;

    @Column(name = "DishName", length = 30)
    private String dishName;
    
    @Column(name = "DishCategory", length = 20)
    private String dishCategory;

    @Column(name = "SellingPrice", precision = 5, scale = 2)
    private BigDecimal price;

    @Column(name = "CostPrice", precision = 5, scale = 2)
    private BigDecimal costPrice;

    public Dish() {}

    public String getDishId() { return dishId; }
    public void setDishId(String dishId) { this.dishId = dishId; }
    public String getDishName() { return dishName; }
    public void setDishName(String dishName) { this.dishName = dishName; }
    public String getDishCategory() { return dishCategory; }
    public void setDishCategory(String dishCategory) { this.dishCategory = dishCategory; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public BigDecimal getCostPrice() { return costPrice; }
    public void setCostPrice(BigDecimal costPrice) { this.costPrice = costPrice; }
}
