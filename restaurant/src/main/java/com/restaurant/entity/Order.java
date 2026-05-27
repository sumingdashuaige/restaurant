package com.restaurant.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "`order`")  // 使用反引号因为order是SQL关键字
public class Order {
    @Id
    @Column(name = "OrderID", length = 15)
    private String orderId;

    @Column(name = "OrderTime")
    private LocalDateTime orderTime;

    @Column(name = "ConsumptionAmount", precision = 10, scale = 2)
    private BigDecimal consumptionAmount;

    @Column(name = "TableID", length = 5)
    private String tableId;

    @Column(name = "EmployeeID", length = 8)
    private String employeeId;

    @Column(name = "CustomerID", length = 10)
    private String customerId;
    
    @Column(name = "PayStatus", length = 10)
    private String payStatus;

    public Order() {}

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public LocalDateTime getOrderTime() { return orderTime; }
    public void setOrderTime(LocalDateTime orderTime) { this.orderTime = orderTime; }
    public BigDecimal getConsumptionAmount() { return consumptionAmount; }
    public void setConsumptionAmount(BigDecimal consumptionAmount) { this.consumptionAmount = consumptionAmount; }
    public String getTableId() { return tableId; }
    public void setTableId(String tableId) { this.tableId = tableId; }
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getPayStatus() { return payStatus; }
    public void setPayStatus(String payStatus) { this.payStatus = payStatus; }
}
