# Hướng dẫn chạy kiểm thử Katalon Studio (`KiemThu_DoAnVat`)

1. **Chuẩn bị**:
   - Khởi động web ASP.NET MVC 5 tại `http://localhost:61445` (IIS Express / Visual Studio).
   - Đảm bảo SQL Server LocalDB `(localdb)\MSSQLLocalDB` đang chạy với DB `DoAnVatA3`.
2. **Thứ tự chạy**:
   - Chạy **`Test Suites/TS_Smoke`** trước (10 TC luồng sống còn).
   - Nếu `TS_Smoke` ổn định, chạy **`Test Suites/TS_Regression`** (132 TC tự động) hoặc **`Test Suites/TSC_All`**.
3. **Xuất báo cáo HTML**:
   - Sau khi chạy xong mỗi Suite, vào `Reports/<Tên Suite>/<Timestamp>/` trong Katalon Studio để xem hoặc export **HTML Report** (ảnh chụp màn hình lỗi nằm tại `Reports/Screenshots/`).
4. **Phân biệt Fail**:
   - **Fail do Bug web**: Khi TC fail ở các bước đã đánh dấu `BUG_01..BUG_08` (ví dụ `TC_DH_08`, `TC_VNP_01`, `TC_VNP_02`, `TC_BM_01`).
   - **Fail do Script sai**: Khi lỗi `StepFailedException` do timeout, locator không tìm thấy, hoặc dữ liệu DB thay đổi.
5. **Reset DB / Tồn kho**:
   - Các TC phụ thuộc tồn kho `id=27` đã tự gọi `WebHelpers.resetStock(27, 4)`. Nếu cần reset toàn bộ DB, chạy lại script `Database/DoAnVatA3_Full.sql`.
