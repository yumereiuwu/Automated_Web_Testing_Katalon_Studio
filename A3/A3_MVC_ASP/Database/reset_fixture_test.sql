/*
   Test-only fixture reset. This script is hard-bound to DoAnVatA3_Test.
   Create/use a separate test database and point the test application to it
   before running this script. It deliberately cannot target DoAnVatA3.

   Fixture sources in the repository:
   - Product 24: TC_GH_08 expects 35,000; UpdateTonKho_Test.sql sets stock to 100.
   - Product 26 (Danisa): TC_GH_06 uses /SanPham/ChiTiet/26; TC_GH_02 expects
     300,000 with 10% discount (270,000); TC_GH_05 expects stock cap 30.
     UpdateTonKho_Test.sql sets stock to 30.
   - Product 27: TC_GH_08 and TC_DH_21 expect 40,000; UpdateTonKho_Test.sql
     sets stock to 20.
   Values above are test expectations, not a live database read.
*/
USE [DoAnVatA3_Test];
GO

IF DB_NAME() <> N'DoAnVatA3_Test'
    THROW 51000, 'Safety stop: this fixture may run only in DoAnVatA3_Test.', 1;
GO

SET XACT_ABORT ON;

BEGIN TRY
    BEGIN TRANSACTION;

    UPDATE dbo.SanPham
       SET GiaBan = 35000,
           PhanTramGiam = 0,
           SoLuongTon = 100
     WHERE MaSanPham = 24;
    IF @@ROWCOUNT <> 1
        THROW 51001, 'Fixture reset expected exactly one SanPham row for id=24.', 1;

    UPDATE dbo.SanPham
       SET GiaBan = 300000,
           PhanTramGiam = 10,
           SoLuongTon = 30
     WHERE MaSanPham = 26;
    IF @@ROWCOUNT <> 1
        THROW 51002, 'Fixture reset expected exactly one SanPham row for id=26.', 1;

    UPDATE dbo.SanPham
       SET GiaBan = 40000,
           PhanTramGiam = 0,
           SoLuongTon = 20
     WHERE MaSanPham = 27;
    IF @@ROWCOUNT <> 1
        THROW 51003, 'Fixture reset expected exactly one SanPham row for id=27.', 1;

    COMMIT TRANSACTION;
END TRY
BEGIN CATCH
    IF @@TRANCOUNT > 0
        ROLLBACK TRANSACTION;
    THROW;
END CATCH;

SELECT MaSanPham, TenSanPham, GiaBan, PhanTramGiam, SoLuongTon
FROM dbo.SanPham
WHERE MaSanPham IN (24, 26, 27)
ORDER BY MaSanPham;
GO
