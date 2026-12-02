# Kiểm thử tự động — Web bán đồ ăn vặt "Ăn vặt ngon"

## 1. Giới thiệu & Môi trường
- **Web AUT**: ASP.NET MVC 5 + EF6, chạy tại `http://localhost:61445`
- **Database**: SQL Server LocalDB `(localdb)\MSSQLLocalDB`, DB `DoAnVatA3`
- **Công cụ**: Katalon Studio Enterprise 11.7.0, trình duyệt Chrome

## 2. Cách mở và chạy dự án
1. Khởi chạy web ASP.NET MVC tại `http://localhost:61445`.
2. Mở **Katalon Studio** → **File → Open Project** → chọn `D:\test_case\KiemThu_DoAnVat`.
3. Chạy **`Test Suites/TS_Smoke`** trước, sau đó chạy **`Test Suites/TS_Regression`** (chi tiết xem [HUONG_DAN_CHAY.md](HUONG_DAN_CHAY.md)).

## 3. Phân công (Tổng 135 TC)
- **Hà Anh (71 TC)** — nhánh `ha-anh`, file `BaoCao_TestCase_HaAnh.xlsx`
- **Hồng Hà (64 TC)** — nhánh `hong-ha`, file `BaoCao_TestCase_HongHa.xlsx`
- Chi tiết từng module và danh sách ID xem tại [PHAN_CONG.md](PHAN_CONG.md).

## 4. Lệnh đẩy lên GitHub
```bash
git remote add origin <URL_REPO>
git push -u origin main
git push -u origin ha-anh
git push -u origin hong-ha
```

## 5. Quy trình làm việc nhóm (Pull Request)
1. Mỗi người làm việc trên nhánh riêng (`ha-anh` hoặc `hong-ha`), tạo Pull Request vào `main` khi hoàn thành.
2. **File dùng chung** (`WebHelpers.groovy`, `Test Suites/*`, `Profiles/*`, `BaoCao_TestCase_v4.xlsx`): luôn `git pull origin main` trước khi sửa để tránh xung đột; file Excel tổng hợp `BaoCao_TestCase_v4.xlsx` gộp sau cùng.
