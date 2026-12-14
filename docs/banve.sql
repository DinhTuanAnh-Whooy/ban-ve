CREATE DATABASE IF NOT EXISTS ban_ve
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE ban_ve;

DROP TABLE IF EXISTS ve;
DROP TABLE IF EXISTS chuyen_di;
DROP TABLE IF EXISTS phuong_tien;
DROP TABLE IF EXISTS tuyen_duong;

-- 1. Tuyến đường
CREATE TABLE tuyen_duong (
    ma_tuyen    VARCHAR(10)  PRIMARY KEY,
    diem_di     VARCHAR(100) NOT NULL,
    diem_den    VARCHAR(100) NOT NULL,
    khoang_cach INT          NOT NULL
);

-- 2. Phương tiện (Máy bay / Xe khách)
CREATE TABLE phuong_tien (
    ma_pt   VARCHAR(10) PRIMARY KEY,
    so_hieu VARCHAR(20) NOT NULL,
    loai_pt VARCHAR(30) NOT NULL,
    so_ghe  INT         NOT NULL
);

-- 3. Chuyến đi (Máy bay / Xe khách)
CREATE TABLE chuyen_di (
    ma_chuyen  VARCHAR(15) PRIMARY KEY,
    ma_tuyen   VARCHAR(10) NOT NULL,
    ma_pt      VARCHAR(10) NOT NULL,
    ngay_di    DATE        NOT NULL,
    gio_di     VARCHAR(10) NOT NULL,
    gia_ve     INT         NOT NULL,
    trang_thai VARCHAR(30) DEFAULT 'Mở bán',
    FOREIGN KEY (ma_tuyen) REFERENCES tuyen_duong(ma_tuyen),
    FOREIGN KEY (ma_pt)    REFERENCES phuong_tien(ma_pt)
);

-- 4. Vé đã bán
CREATE TABLE ve (
    ma_ve      VARCHAR(20)  PRIMARY KEY,
    ma_chuyen  VARCHAR(15)  NOT NULL,
    ho_ten     VARCHAR(100) NOT NULL,
    sdt        VARCHAR(15)  NOT NULL,
    ghe        VARCHAR(50)  NOT NULL,
    ngay_dat   DATE         NOT NULL,
    tong_tien  INT          NOT NULL,
    trang_thai VARCHAR(30)  DEFAULT 'Đã thanh toán',
    FOREIGN KEY (ma_chuyen) REFERENCES chuyen_di(ma_chuyen)
);

-- Dữ liệu mẫu (cả Máy bay và Xe khách)
INSERT INTO tuyen_duong VALUES
('T01', 'Hà Nội', 'TP. Hồ Chí Minh', 1700),
('T02', 'Hà Nội', 'Đà Nẵng', 770),
('T03', 'Hà Nội', 'Hải Phòng', 120),
('T04', 'TP. Hồ Chí Minh', 'Nha Trang', 350);

INSERT INTO phuong_tien VALUES
('MB01', 'VN-A321',   'Máy bay',  32),
('MB02', 'VJ-A320',   'Máy bay',  32),
('XK01', '29B-12345', 'Xe khách', 32),
('XK02', '51B-67890', 'Xe khách', 32);

INSERT INTO chuyen_di VALUES
('VN123', 'T01', 'MB01', '2026-12-15', '06:00', 1850000, 'Mở bán'),
('VJ456', 'T02', 'MB02', '2026-12-15', '13:30', 1100000, 'Mở bán'),
('XK101', 'T03', 'XK01', '2026-12-16', '07:30',  150000, 'Mở bán'),
('XK202', 'T04', 'XK02', '2026-12-16', '21:00',  280000, 'Mở bán');

INSERT INTO ve VALUES
('VE001', 'VN123', 'Nguyễn Văn An',  '0912345678', 'A1, A2', '2026-12-10', 3700000, 'Đã thanh toán'),
('VE002', 'XK101', 'Trần Thị Bình',  '0987654321', 'B1, B2', '2026-12-11',  300000, 'Đã thanh toán'),
('VE003', 'VJ456', 'Lê Hoàng Cường', '0905111222', 'C3',     '2026-12-12', 1100000, 'Đã hủy'),
('VE004', 'XK202', 'Phạm Minh Đức',  '0933444555', 'A3',     '2026-12-12',  280000, 'Đã thanh toán');
