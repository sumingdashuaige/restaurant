package com.restaurant.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderDTO(String orderId, LocalDateTime orderTime, BigDecimal consumptionAmount, String tableId, String employeeId) {}
