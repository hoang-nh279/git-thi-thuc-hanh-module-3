use  student_manager_db;
CREATE TABLE mat_bang (
    ma_mb VARCHAR(20) PRIMARY KEY,
    dien_tich DOUBLE NOT NULL CHECK (dien_tich > 20),
    trang_thai ENUM('Trống', 'Hạ tầng', 'Đầy đủ') NOT NULL,
    tang INT NOT NULL CHECK (tang BETWEEN 1 AND 15),
    loai_vp ENUM('Văn phòng chia sẻ', 'Văn phòng trọn gói') NOT NULL,
    mo_ta TEXT,
    gia DOUBLE NOT NULL CHECK (gia > 1000000),
    start_date DATE NOT NULL,
    end_date DATE NOT NULL
);
INSERT INTO mat_bang (ma_mb, dien_tich, trang_thai, tang, loai_vp, mo_ta, gia, start_date, end_date) VALUES
('A01-01-01', 30, 'Trống', 2, 'Văn phòng chia sẻ', 'Văn phòng nhỏ cho 5 người', 2000000, '2025-01-01', '2025-08-01'),
('B02-03-05', 45, 'Đầy đủ', 5, 'Văn phòng trọn gói', 'Phòng họp 10 người, full nội thất', 5000000, '2025-02-15', '2025-12-15'),
('C03-07-02', 60, 'Hạ tầng', 7, 'Văn phòng chia sẻ', 'Chưa có nội thất, phù hợp công ty nhỏ', 3000000, '2025-03-01', '2026-01-01'),
('D04-10-08', 120, 'Đầy đủ', 10, 'Văn phòng trọn gói', 'Nguyên sàn, đầy đủ tiện nghi', 15000000, '2025-04-01', '2026-04-15'),
('E05-12-03', 25, 'Trống', 12, 'Văn phòng chia sẻ', 'Phòng làm việc yên tĩnh', 2500000, '2025-05-10', '2025-12-10');
select * from mat_bang;
ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY '123456';
FLUSH PRIVILEGES;