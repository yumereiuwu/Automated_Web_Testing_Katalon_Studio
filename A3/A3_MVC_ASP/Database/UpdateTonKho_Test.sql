USE DoAnVatA3;
GO

-- Cập nhật tồn kho trước khi chạy test (chưa thực thi)
UPDATE dbo.SanPham SET SoLuongTon = 100 WHERE MaSanPham = 24;
UPDATE dbo.SanPham SET SoLuongTon = 30  WHERE MaSanPham = 25;
UPDATE dbo.SanPham SET SoLuongTon = 30  WHERE MaSanPham = 26;
UPDATE dbo.SanPham SET SoLuongTon = 20  WHERE MaSanPham = 27;
GO

-- Kiểm tra lại kết quả sau khi chạy
SELECT MaSanPham, TenSanPham, SoLuongTon
FROM dbo.SanPham
WHERE MaSanPham IN (24, 25, 26, 27)
ORDER BY MaSanPham;
GO
