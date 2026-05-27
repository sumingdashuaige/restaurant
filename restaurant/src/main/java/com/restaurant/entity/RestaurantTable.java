package com.restaurant.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "`table`")  // 使用反引号因为table是SQL关键字
public class RestaurantTable {
    @Id
    @Column(name = "TableID", length = 5)
    private String tableId;

    @Column(name = "UsageStatus", length = 10)
    private String usageStatus;
    
    @Column(name = "TableType", length = 10)
    private String tableType;

    public RestaurantTable() {}

    public String getTableId() { return tableId; }
    public void setTableId(String tableId) { this.tableId = tableId; }
    public String getUsageStatus() { return usageStatus; }
    public void setUsageStatus(String usageStatus) { this.usageStatus = usageStatus; }
    public String getTableType() { return tableType; }
    public void setTableType(String tableType) { this.tableType = tableType; }
}
