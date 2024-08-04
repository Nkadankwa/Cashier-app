-- Table structure for db_casher
DROP TABLE IF EXISTS db_casher;
CREATE TABLE db_casher (
  Casher_ID INTEGER PRIMARY KEY AUTOINCREMENT,
  Casher_Code TEXT DEFAULT NULL,
  Casher_Name TEXT DEFAULT NULL,
  Casher_PWD TEXT DEFAULT NULL,
  Casher_Status INTEGER NOT NULL,
  Casher_Type INTEGER NOT NULL,
  Casher_LastLoginDateTime TEXT NOT NULL
);

-- Records of db_casher
INSERT INTO db_casher (Casher_Code, Casher_Name, Casher_PWD, Casher_Status, Casher_Type, Casher_LastLoginDateTime) VALUES
('10001', 'Tom', '12345', 1, 0, '0001-01-01 00:00:00'),
('10002', 'Tom123', '123', 0, 1, '0001-01-01 00:00:00');

-- Table structure for db_cashmachineinfo
DROP TABLE IF EXISTS db_cashmachineinfo;
CREATE TABLE db_cashmachineinfo (
  CashMachineInfo_ID INTEGER PRIMARY KEY AUTOINCREMENT,
  CashMachineInfo_Code TEXT DEFAULT NULL,
  CashMachineInfo_Status TEXT DEFAULT NULL
);

-- Table structure for db_discountpriceinfo
DROP TABLE IF EXISTS db_discountpriceinfo;
CREATE TABLE db_discountpriceinfo (
  DiscountPrice_ID INTEGER PRIMARY KEY AUTOINCREMENT,
  Product_ID INTEGER NOT NULL,
  DiscountPrice_Type INTEGER DEFAULT NULL,
  DiscountPrice_Price REAL NOT NULL,
  DiscountPrice_Percent INTEGER NOT NULL,
  DiscountPrice_StartDate TEXT DEFAULT NULL,
  DiscountPrice_EndDate TEXT DEFAULT NULL,
  DiscountPrice_State INTEGER NOT NULL,
  Casher_ID INTEGER NOT NULL
);

-- Records of db_discountpriceinfo
INSERT INTO db_discountpriceinfo (Product_ID, DiscountPrice_Type, DiscountPrice_Price, DiscountPrice_Percent, DiscountPrice_StartDate, DiscountPrice_EndDate, DiscountPrice_State, Casher_ID) VALUES
(1, 0, 0.00, 80, '2022-04-01 00:00:00', '2023-05-05 00:00:00', 1, 0),
(2, 1, 0.40, 0, '2022-04-01 00:00:00', '2023-05-01 00:00:00', 1, 1),
(3, 0, 0.00, 60, '2022-05-01 00:00:00', '2022-05-29 00:00:00', 0, 0),
(4, 0, 0.00, 80, '2022-04-01 00:00:00', '2023-05-05 00:00:00', 1, 0),
(5, 1, 0.40, 0, '2022-04-01 00:00:00', '2023-05-01 00:00:00', 1, 1),
(6, 0, 0.00, 80, '2022-04-01 00:00:00', '2023-05-05 00:00:00', 1, 0),
(7, 1, 0.40, 0, '2022-04-01 00:00:00', '2023-05-01 00:00:00', 1, 1),
(8, 0, 0.00, 80, '2022-04-01 00:00:00', '2023-05-05 00:00:00', 1, 0),
(9, 1, 0.40, 0, '2022-04-01 00:00:00', '2023-05-01 00:00:00', 1, 1),
(10, 2, 0.30, 80, '2023-08-01 00:00:00', '2023-08-20 00:00:00', 0, 0);

-- Table structure for db_productinfo
DROP TABLE IF EXISTS db_productinfo;
CREATE TABLE db_productinfo (
  Product_ID INTEGER PRIMARY KEY AUTOINCREMENT,
  Product_Code TEXT DEFAULT NULL,
  Product_Name TEXT DEFAULT NULL,
  Product_Unit TEXT DEFAULT NULL,
  Product_Amount REAL NOT NULL,
  Product_NormalPrice REAL NOT NULL,
  Product_Status INTEGER NOT NULL,
  CasherID INTEGER NOT NULL
);

-- Records of db_productinfo
INSERT INTO db_productinfo (Product_Code, Product_Name, Product_Unit, Product_Amount, Product_NormalPrice, Product_Status, CasherID) VALUES
('10000001', 'Apple', 'Piece', 23.40, 5.20, 0, 1),
('10000002', 'Banana', 'Piece', 23.40, 3.20, 0, 1),
('10000003', 'Orange', 'Piece', 23.40, 33.20, 0, 1),
('10000004', 'Watermelon', 'Piece', 23.40, 2.20, 0, 1),
('10000005', 'Mango', 'Piece', 23.40, 54.20, 0, 1),
('10000006', 'Smartphone', 'Unit', 23.40, 3.20, 0, 1),
('10000007', 'Notebook', 'Unit', 300.00, 14.20, 0, 1),
('10000008', 'Jelly', 'Piece', 600.00, 23.00, 0, 1),
('10000009', 'Cherry', 'Kg', 100.00, 200.00, 0, 7),
('10000010', 'Item 11', '55', 100.00, 53.00, 0, 1),
('10000012', 'Item 1', '1', 100.00, 1.00, 0, 1);

-- Table structure for db_saledetailinfo
DROP TABLE IF EXISTS db_saledetailinfo;
CREATE TABLE db_saledetailinfo (
  SaleDetailInfo_ID INTEGER PRIMARY KEY AUTOINCREMENT,
  SaleInfo_Code TEXT DEFAULT NULL,
  Product_ID INTEGER NOT NULL,
  DiscountPriceInfo_ID INTEGER DEFAULT NULL,
  Amount REAL NOT NULL,
  NormalPayment REAL NOT NULL,
  DiscountPayment REAL NOT NULL,
  FinalPayment REAL NOT NULL,
  NormalUnitPrice REAL NOT NULL,
  DiscountUnitPrice REAL NOT NULL
);

-- Records of db_saledetailinfo
INSERT INTO db_saledetailinfo (SaleInfo_Code, Product_ID, DiscountPriceInfo_ID, Amount, NormalPayment, DiscountPayment, FinalPayment, NormalUnitPrice, DiscountUnitPrice) VALUES
('20225130011000010', 1, 1, 1.00, 5.20, 4.16, 4.16, 5.20, 4.16),
('20225250011000010', 1, 1, 1.60, 8.32, 6.66, 6.66, 5.20, 4.16),
('20225250011000010', 2, 2, 1.60, 5.12, 0.64, 0.64, 3.20, 0.40),
('20225300011000010', 1, 1, 5.00, 26.00, 20.80, 20.80, 5.20, 4.16),
('20225300011000011', 2, 2, 1.00, 3.20, 0.40, 0.40, 3.20, 0.40),
('20226270011000010', 1, 1, 2.30, 11.96, 9.57, 9.57, 5.20, 4.16),
('20226270011000010', 3, -1, 10.00, 332.00, 0.00, 332.00, 33.20, 0.00),
('20226270011000010', 5, -1, 2.60, 140.92, 0.00, 140.92, 54.20, 0.00),
('2023650011000010', 1, -1, 1.00, 5.20, 0.00, 5.20, 5.20, 0.00),
('2023720011000010', 1, -1, 25.00, 130.00, 0.00, 130.00, 5.20, 0.00),
('2023720011000010', 2, -1, 10.00, 32.00, 0.00, 32.00, 3.20, 0.00);

-- Table structure for db_saleinfo
DROP TABLE IF EXISTS db_saleinfo;
CREATE TABLE db_saleinfo (
  SaleInfo_ID INTEGER PRIMARY KEY AUTOINCREMENT,
  Casher_ID INTEGER NOT NULL,
  SaleInfo_Code TEXT NOT NULL,
  SaleInfo_TotalNormalPayment REAL NOT NULL,
  SaleInfo_TotalPayment REAL NOT NULL,
  SaleInfo_DiscountTotal REAL NOT NULL,
  SaleInfo_ClientPay REAL NOT NULL,
  SaleInfo_Charge REAL NOT NULL,
  SaleInfo_PayType INTEGER NOT NULL,
  SaleInfo_Date TEXT NOT NULL,
  SaleInfo_State TEXT DEFAULT NULL
);

-- Records of db_saleinfo
INSERT INTO db_saleinfo (Casher_ID, SaleInfo_Code, SaleInfo_TotalNormalPayment, SaleInfo_TotalPayment, SaleInfo_DiscountTotal, SaleInfo_ClientPay, SaleInfo_Charge, SaleInfo_PayType, SaleInfo_Date, SaleInfo_State) VALUES
(1, '20225300011000010', 26.00, 20.80, 5.20, 21.00, 0.20, 1, '2022-05-30 09:26:32', 'Paid'),
(2, '20226130011000010', 26.00, 20.80, 5.20, 21.00, 0.20, 1, '2022-05-30 09:26:32', 'Paid'),
(2, '20226270011000010', 26.00, 20.80, 5.20, 21.00, 0.20, 1, '2022-05-30 09:26:32', 'Paid'),
(1, '20227200011000010', 26.00, 20.80, 5.20, 21.00, 0.20, 1, '2022-05-30 09:26:32', 'Paid'),
(1, '20237200011000010', 30.00, 30.00, 0.00, 30.00, 0.00, 1, '2022-05-30 09:26:32', 'Paid');