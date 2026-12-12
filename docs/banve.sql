-- ============================================================
-- Cơ sở dữ liệu: Hệ thống Bán Vé Máy Bay
-- MySQL 8.0+ | Charset: utf8mb4
-- ============================================================

CREATE DATABASE IF NOT EXISTS ban_ve_may_bay
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE ban_ve_may_bay;

-- Xóa bảng cũ theo thứ tự khóa ngoại (để chạy lại script không bị lỗi)
DROP TABLE IF EXISTS ve_may_bay;
DROP TABLE IF EXISTS chuyen_bay;
DROP TABLE IF EXISTS may_bay;
DROP TABLE IF EXISTS tuyen_bay;

-- ============================================================
-- 1. Bảng TUYẾN BAY (Dữ liệu phụ - Thành viên 1)
-- ============================================================
CREATE TABLE tuyen_bay (
    ma_tuyen    VARCHAR(10)  NOT NULL,
    diem_di     VARCHAR(100) NOT NULL,
    diem_den    VARCHAR(100) NOT NULL,
    khoang_cach INT          NOT NULL CHECK (khoang_cach > 0),
    PRIMARY KEY (ma_tuyen)
) ENGINE=InnoDB;

-- ============================================================
-- 2. Bảng MÁY BAY (Dữ liệu phụ - Thành viên 1)
-- ============================================================
CREATE TABLE may_bay (
    ma_mb    VARCHAR(10) NOT NULL,
    so_hieu  VARCHAR(20) NOT NULL UNIQUE,
    loai_mb  VARCHAR(50) NOT NULL,
    so_ghe   INT         NOT NULL CHECK (so_ghe > 0),
    PRIMARY KEY (ma_mb)
) ENGINE=InnoDB;

-- ============================================================
-- 3. Bảng CHUYẾN BAY (Dữ liệu chính - Thành viên 1 & 2)
-- ============================================================
CREATE TABLE chuyen_bay (
    ma_chuyen  VARCHAR(15) NOT NULL,
    ma_tuyen   VARCHAR(10) NOT NULL,
    ma_mb      VARCHAR(10) NOT NULL,
    ngay_di    DATE        NOT NULL,
    gio_di     VARCHAR(5)  NOT NULL,
    gio_den    VARCHAR(5)  NOT NULL,
    gia_ve     INT         NOT NULL CHECK (gia_ve > 0),
    trang_thai VARCHAR(30) NOT NULL DEFAULT 'Mở bán',
    PRIMARY KEY (ma_chuyen),
    CONSTRAINT fk_chuyen_tuyen FOREIGN KEY (ma_tuyen) REFERENCES tuyen_bay(ma_tuyen)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_chuyen_maybay FOREIGN KEY (ma_mb) REFERENCES may_bay(ma_mb)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================================
-- 4. Bảng VÉ MÁY BAY (Giao dịch - Thành viên 2 & 3)
-- ============================================================
CREATE TABLE ve_may_bay (
    ma_ve         VARCHAR(25)  NOT NULL,
    ma_chuyen     VARCHAR(15)  NOT NULL,
    ho_ten        VARCHAR(100) NOT NULL,
    sdt           VARCHAR(15)  NOT NULL,
    email         VARCHAR(100),
    danh_sach_ghe VARCHAR(100) NOT NULL,
    so_luong_ghe  INT          NOT NULL CHECK (so_luong_ghe > 0),
    hinh_thuc_tt  VARCHAR(50)  NOT NULL DEFAULT 'Tiền mặt',
    ghi_chu       TEXT,
    ngay_dat      DATE         NOT NULL,
    tong_tien     BIGINT       NOT NULL CHECK (tong_tien >= 0),
    trang_thai    VARCHAR(30)  NOT NULL DEFAULT 'Đã thanh toán',
    PRIMARY KEY (ma_ve),
    CONSTRAINT fk_ve_chuyen FOREIGN KEY (ma_chuyen) REFERENCES chuyen_bay(ma_chuyen)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================================
-- DỮ LIỆU MẪU (Để cả 3 thành viên test ngay khi code)
-- ============================================================

INSERT INTO tuyen_bay (ma_tuyen, diem_di, diem_den, khoang_cach) VALUES
('T01', 'Hà Nội', 'TP. Hồ Chí Minh', 1700),
('T02', 'Hà Nội', 'Đà Nẵng', 770),
('T03', 'Hà Nội', 'Hải Phòng', 120),
('T04', 'TP. Hồ Chí Minh', 'Nha Trang', 350),
('T05', 'Đà Nẵng', 'Nha Trang', 450);

INSERT INTO may_bay (ma_mb, so_hieu, loai_mb, so_ghe) VALUES
('MB01', 'VN-A321', 'Airbus A321', 32),
('MB02', 'VJ-A320', 'Airbus A320', 32),
('MB03', 'VN-B737', 'Boeing 737',  32),
('MB04', 'VN-A322', 'Airbus A321', 32),
('MB05', 'VJ-A321', 'Airbus A320', 32);

INSERT INTO chuyen_bay (ma_chuyen, ma_tuyen, ma_mb, ngay_di, gio_di, gio_den, gia_ve, trang_thai) VALUES
('VN123', 'T01', 'MB01', '2026-12-15', '06:00', '08:10', 1850000, 'Mở bán'),
('VJ456', 'T01', 'MB02', '2026-12-15', '13:30', '15:40', 1290000, 'Mở bán'),
('VN201', 'T02', 'MB03', '2026-12-16', '09:15', '10:35', 1100000, 'Mở bán'),
('BL312', 'T04', 'MB04', '2026-12-16', '18:40', '19:50',  990000, 'Mở bán'),
('VN202', 'T03', 'MB01', '2026-12-15', '07:30', '08:15',  850000, 'Mở bán'),
('VN203', 'T03', 'MB04', '2026-12-17', '15:00', '15:45',  850000, 'Mở bán'),
('VJ501', 'T04', 'MB05', '2026-12-16', '21:00', '22:10',  950000, 'Mở bán'),
('VN502', 'T05', 'MB03', '2026-12-17', '20:00', '21:10',  880000, 'Mở bán');

INSERT INTO ve_may_bay (ma_ve, ma_chuyen, ho_ten, sdt, email, danh_sach_ghe, so_luong_ghe, hinh_thuc_tt, ghi_chu, ngay_dat, tong_tien, trang_thai) VALUES
('VE20261210-001', 'VN123', 'Nguyễn Văn An',  '0912345678', 'an.nguyen@gmail.com',  'A1, A2', 2, 'Chuyển khoản',  '',                  '2026-12-10', 3700000, 'Đã thanh toán'),
('VE20261210-002', 'VJ456', 'Trần Thị Bình',  '0987654321', 'binh.tran@gmail.com',  'C3, C4', 2, 'Tiền mặt',      'Hành lý ký gửi',    '2026-12-10', 2580000, 'Đã thanh toán'),
('VE20261211-001', 'VJ456', 'Lê Hoàng Cường', '0905111222', 'cuong.le@gmail.com',   'D4',     1, 'Thẻ ngân hàng', 'Khách đổi lịch',    '2026-12-11', 1290000, 'Đã hủy'),
('VE20261211-002', 'VN201', 'Phạm Minh Đức',  '0933444555', 'duc.pham@gmail.com',   'B1, B2', 2, 'Chuyển khoản',  '',                  '2026-12-11', 2200000, 'Đã thanh toán'),
('VE20261212-001', 'BL312', 'Hoàng Thu Hà',   '0977888999', 'ha.hoang@gmail.com',   'A3',     1, 'Tiền mặt',      '',                  '2026-12-12',  990000, 'Đã thanh toán'),
('VE20261212-002', 'VN502', 'Đỗ Quang Huy',   '0944555666', 'huy.do@gmail.com',     'C1, C2', 2, 'Thẻ ngân hàng', 'Ngồi gần cửa sổ',   '2026-12-12', 1760000, 'Đã thanh toán');
