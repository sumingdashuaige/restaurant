/*
 Navicat Premium Dump SQL

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80029 (8.0.29)
 Source Host           : localhost:3306
 Source Schema         : restaurantmanagement

 Target Server Type    : MySQL
 Target Server Version : 80029 (8.0.29)
 File Encoding         : 65001

 Date: 24/10/2025 09:49:40
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for comment
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment`  (
  `commentid` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `OrderID` char(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `CommentContent` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  `StarRating` tinyint NULL DEFAULT NULL,
  `CommentTime` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`commentid`) USING BTREE,
  UNIQUE INDEX `OrderID`(`OrderID` ASC) USING BTREE,
  CONSTRAINT `comment_ibfk_1` FOREIGN KEY (`OrderID`) REFERENCES `order` (`OrderID`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `comment_chk_1` CHECK (`StarRating` between 1 and 5)
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of comment
-- ----------------------------
INSERT INTO `comment` VALUES (' CMT20250628003', 'ORD20250628001', '味道不错，服务态度好', 4, '2025-09-08 10:01:35');
INSERT INTO `comment` VALUES ('CMT20250628002', 'ORD20250628002', '期待下次体验', 3, '2025-09-08 10:01:35');
INSERT INTO `comment` VALUES ('CMT20251015023', 'ORD20251015023', '老吃家来了，这家豪赤的一匹', 5, '2025-10-15 10:33:00');
INSERT INTO `comment` VALUES ('CMT20251018000', 'ORD20251018000', '香香的，软软的，嘿嘿', 5, '2025-10-18 11:30:00');

-- ----------------------------
-- Table structure for customer
-- ----------------------------
DROP TABLE IF EXISTS `customer`;
CREATE TABLE `customer`  (
  `CustomerID` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `gender` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `Password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`CustomerID`) USING BTREE,
  UNIQUE INDEX `Phone`(`phone` ASC) USING BTREE,
  INDEX `idx_Customer_Name`(`name` ASC) USING BTREE,
  CONSTRAINT `customer_chk_1` CHECK (`gender` in (_utf8mb4'男',_utf8mb4'女'))
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of customer
-- ----------------------------
INSERT INTO `customer` VALUES ('C0000', '梁铭', '18378510808', '男', '2697617354@qq.com', '040708');
INSERT INTO `customer` VALUES ('C0001', '张三', '13812345678', '男', NULL, '123456');
INSERT INTO `customer` VALUES ('C0002', '李四', '13987654321', '男', NULL, '123456');
INSERT INTO `customer` VALUES ('C0006', '赵栢毅', '18212341234', '男', '', '12345678');

-- ----------------------------
-- Table structure for dish
-- ----------------------------
DROP TABLE IF EXISTS `dish`;
CREATE TABLE `dish`  (
  `DishID` char(6) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `DishName` char(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `DishCategory` char(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `SellingPrice` decimal(9, 2) NOT NULL,
  `CostPrice` decimal(9, 2) NOT NULL,
  PRIMARY KEY (`DishID`) USING BTREE,
  INDEX `idx_Dish_Name_Category`(`DishName` ASC, `DishCategory` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dish
-- ----------------------------
INSERT INTO `dish` VALUES ('D0001', '鱼香肉丝', '热菜', 38.00, 18.00);
INSERT INTO `dish` VALUES ('D0002', '冰粉', '甜品', 8.00, 3.50);
INSERT INTO `dish` VALUES ('D0003', '神仙水', '饮品', 99.00, 19.00);
INSERT INTO `dish` VALUES ('S8888', '蒙星豪', '主食', 888.00, 0.00);

-- ----------------------------
-- Table structure for employee
-- ----------------------------
DROP TABLE IF EXISTS `employee`;
CREATE TABLE `employee`  (
  `EmployeeID` char(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `gender` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `age` int NULL DEFAULT NULL,
  `position` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`EmployeeID`) USING BTREE,
  INDEX `idx_Employee_Name`(`name` ASC) USING BTREE,
  CONSTRAINT `employee_chk_1` CHECK (`gender` in (_utf8mb4'男',_utf8mb4'女')),
  CONSTRAINT `employee_chk_2` CHECK (`age` > 0)
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of employee
-- ----------------------------
INSERT INTO `employee` VALUES ('BOSS', '梁铭', '男', 21, '老板', '123456');
INSERT INTO `employee` VALUES ('E0001', '王芳', '女', 25, '服务员', '123456');
INSERT INTO `employee` VALUES ('E0002', '刘强', '男', 30, '厨师', '123456');
INSERT INTO `employee` VALUES ('E0006', '吴家俊', '男', 20, '厨神', '123456');
INSERT INTO `employee` VALUES ('E6666', '何泰翀', '男', 20, '服❤️务💕员', '666666');
INSERT INTO `employee` VALUES ('E8888', '蒙星豪', '男', 18, '服❤️务❤️员', '88888888');

-- ----------------------------
-- Table structure for order
-- ----------------------------
DROP TABLE IF EXISTS `order`;
CREATE TABLE `order`  (
  `OrderID` char(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `CustomerID` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `TableID` char(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `EmployeeID` char(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `OrderTime` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `ConsumptionAmount` decimal(10, 2) NOT NULL,
  `PayStatus` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`OrderID`) USING BTREE,
  INDEX `CustomerID`(`CustomerID` ASC) USING BTREE,
  INDEX `TableID`(`TableID` ASC) USING BTREE,
  INDEX `EmployeeID`(`EmployeeID` ASC) USING BTREE,
  INDEX `idx_Order_Time`(`OrderTime` ASC) USING BTREE,
  INDEX `idx_Order_Amount`(`ConsumptionAmount` ASC) USING BTREE,
  CONSTRAINT `order_ibfk_1` FOREIGN KEY (`CustomerID`) REFERENCES `customer` (`CustomerID`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `order_ibfk_2` FOREIGN KEY (`TableID`) REFERENCES `table` (`TableID`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `order_ibfk_3` FOREIGN KEY (`EmployeeID`) REFERENCES `employee` (`EmployeeID`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `order_chk_1` CHECK (`PayStatus` in (_utf8mb4'未支付',_utf8mb4'已支付',_utf8mb4'已取消'))
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order
-- ----------------------------
INSERT INTO `order` VALUES ('ORD20250628001', 'C0001', 'T001', 'E0001', '2025-09-08 09:39:44', 46.00, '已支付');
INSERT INTO `order` VALUES ('ORD20250628002', 'C0002', 'T005', 'E0001', '2025-09-08 09:39:00', 38.00, '已取消');
INSERT INTO `order` VALUES ('ORD20251015023', 'C0006', 'T002', 'E0002', '2025-10-15 10:24:00', 128.00, '已支付');
INSERT INTO `order` VALUES ('ORD20251018000', 'C0000', 'B888', 'E8888', '2025-10-18 11:28:00', 888.00, '已支付');

-- ----------------------------
-- Table structure for orderdetail
-- ----------------------------
DROP TABLE IF EXISTS `orderdetail`;
CREATE TABLE `orderdetail`  (
  `OrderID` char(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `DishID` char(6) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `Quantity` int NULL DEFAULT NULL,
  `Price` decimal(5, 2) NOT NULL,
  PRIMARY KEY (`DishID`) USING BTREE,
  INDEX `idx_OrderDetail_Composite`(`OrderID` ASC, `DishID` ASC) USING BTREE,
  CONSTRAINT `orderdetail_ibfk_1` FOREIGN KEY (`OrderID`) REFERENCES `order` (`OrderID`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `orderdetail_ibfk_2` FOREIGN KEY (`DishID`) REFERENCES `dish` (`DishID`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `orderdetail_chk_1` CHECK (`Quantity` > 0)
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of orderdetail
-- ----------------------------
INSERT INTO `orderdetail` VALUES ('ORD20250628001', 'D0001', 1, 38.00);
INSERT INTO `orderdetail` VALUES ('ORD20250628001', 'D0002', 1, 8.00);

-- ----------------------------
-- Table structure for table
-- ----------------------------
DROP TABLE IF EXISTS `table`;
CREATE TABLE `table`  (
  `TableID` char(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `UsageStatus` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `TableType` char(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`TableID`) USING BTREE,
  INDEX `idx_Table_Status`(`UsageStatus` ASC) USING BTREE,
  CONSTRAINT `table_chk_1` CHECK (`TableType` in (_utf8mb4'单人桌',_utf8mb4'双人桌',_utf8mb4'多人桌'))
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of table
-- ----------------------------
INSERT INTO `table` VALUES ('B888', '预定', '双人桌');
INSERT INTO `table` VALUES ('T001', '预定', '单人桌');
INSERT INTO `table` VALUES ('T002', '空闲', '双人桌');
INSERT INTO `table` VALUES ('T003', '空闲', '双人桌');
INSERT INTO `table` VALUES ('T005', '占用', '多人桌');
INSERT INTO `table` VALUES ('T006', '空闲', '多人桌');

-- ----------------------------
-- Procedure structure for sp_StatisticDishSales
-- ----------------------------
DROP PROCEDURE IF EXISTS `sp_StatisticDishSales`;
delimiter ;;
CREATE PROCEDURE `sp_StatisticDishSales`(IN startDate DATETIME,
    IN endDate DATETIME)
BEGIN
    SELECT 
        D.DishID, D.DishName, D.DishCategory,
        SUM(OD.Quantity) AS TotalQuantity,
        SUM(OD.Price * OD.Quantity) AS TotalSales,
        SUM((OD.Price - D.CostPrice) * OD.Quantity) AS TotalProfit
    FROM Dish D
    JOIN OrderDetail OD ON D.DishID = OD.DishID
    JOIN `Order` O ON OD.OrderID = O.OrderID
    WHERE O.OrderTime BETWEEN startDate AND endDate
    GROUP BY D.DishID, D.DishName, D.DishCategory
    ORDER BY TotalQuantity DESC;
END
;;
delimiter ;

SET FOREIGN_KEY_CHECKS = 1;
