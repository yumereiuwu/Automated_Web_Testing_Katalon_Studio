# THÔNG TIN CHƯƠNG 2 — PHÂN TÍCH YÊU CẦU (DỰ ÁN `KiemThu_DoAnVat`)

> Tài liệu tổng hợp từ mã nguồn web (`A3_MVC_ASP`), cơ sở dữ liệu `DoAnVatA3`, dự án Katalon (`D:\test_case\KiemThu_DoAnVat`) và báo cáo `BaoCao_TestCase_v4.xlsx`. Không chứa mật khẩu, secret key hay token.

---

## 1. Tổng quan website

| Hạng mục | Thông tin ghi nhận | Nguồn |
|---|---|---|
| Tên website / thương hiệu | **Ăn vặt ngon** (`Đồ ăn vặt chất lượng`, slogan: *Ăn là nghiện — Mua là mê*) | `Views/Shared/_Layout.cshtml:26,37,53-56` |
| Công nghệ backend | **ASP.NET MVC 5** (`Microsoft.AspNet.Mvc 5.2.9`), **.NET Framework 4.8.1** | `packages.config:8`, `Web.config:43` |
| ORM & JSON | **Entity Framework 6.4.4** (`DoAnVatA3Context`), **Newtonsoft.Json 13.0.3** | `packages.config:3,16` |
| Cơ sở dữ liệu | SQL Server LocalDB `(localdb)\MSSQLLocalDB`, database **`DoAnVatA3`** | `Web.config:8` |
| Thư viện giao diện | **Bootstrap 5.2.3**, **jQuery 3.7.0**, **jQuery Validation 1.19.5**, **Bootstrap Icons 1.11.3**, font **Be Vietnam Pro** | `packages.config:5-7`, `Views/Shared/_Layout.cshtml:29-30` |
| Địa chỉ chạy local (`baseUrl`) | `http://localhost:61445` | `Profiles/default.glbl:9`, `README.md:4` |
| Cấu trúc thư mục chính | `Controllers/` (12 controller), `Models/` (Entity + ViewModel + `DoAnVatA3Context`), `Views/` (12 thư mục view + `Shared`), `Filters/` (`QuanTriAuthorizeAttribute`), `Helpers/` (`GioHangSessionHelper`), `Services/` (`MomoPaymentService`, `VnpayPaymentService`), `App_Start/`, `Content/`, `Scripts/`. **Không dùng `Areas/`**. | `A3_MVC_ASP/A3_MVC_ASP/` |

---

## 2. Tác nhân (Vai trò)

| Vai trò | Quyền được làm | Bị chặn / Giới hạn | Cơ chế kiểm soát | Nguồn |
|---|---|---|---|---|
| **Khách vãng lai** (chưa đăng nhập) | Xem trang chủ, giới thiệu, sản phẩm, chi tiết, tìm kiếm/gợi ý, tin tức, chính sách, gửi liên hệ; thêm/sửa/xóa giỏ hàng (Session); đặt hàng COD/MoMo/VNPay; đăng ký, đăng nhập, quên mật khẩu (OTP) | Bị chặn truy cập `/Admin/*`, `/BaoCao/*` (chuyển về `/Account/Login`) | Không yêu cầu `[Authorize]` ở phân hệ khách; phân hệ admin chặn bởi `[QuanTriAuthorize]` | `Filters/QuanTriAuthorizeAttribute.cs:8-21` |
| **Khách hàng đã đăng nhập** (`VaiTro = 'KhachHang'`) | Toàn bộ quyền khách vãng lai + tự điền họ tên/SĐT/địa chỉ khi đặt hàng, gắn `MaNguoiDung` vào đơn hàng, đăng xuất | Bị chặn truy cập `/Admin/*`, `/BaoCao/*`; nếu bị khóa (`ConHoatDong = 0`) không đăng nhập được | `Session["VaiTro"] != "QuanTri"` → redirect `/Account/Login`; `DonHangController` đọc `Session["MaNguoiDung"]` | `AccountController.cs:37-49`, `DonHangController.cs:63-76,105` |
| **Quản trị viên** (`VaiTro = 'QuanTri'`) | Toàn bộ quyền phân hệ quản trị: Dashboard, Danh mục, Sản phẩm, Phiếu nhập, Đơn hàng, Tài khoản, Liên hệ, Báo cáo & Xuất Excel | Không được xóa tài khoản `QuanTri` hoặc tự xóa chính mình | `[QuanTriAuthorize]` kiểm tra `Session["VaiTro"] == "QuanTri"` | `QuanTriAuthorizeAttribute.cs:10-14`, `AdminController.cs:297-308` |
| **Vai trò khác** (nhân viên, kho...) | **Không có** (`CHECK` DB chỉ cho `'KhachHang'` hoặc `'QuanTri'`) | - | `CK__NguoiDung__VaiTr...` | `sys.check_constraints` (DB `DoAnVatA3`) |

---

## 3. Chức năng theo module

### Phân hệ Khách hàng
| Module | Chức năng chính | Controller / Action (Route) | Vai trò | Nguồn |
|---|---|---|---|---|
| Trang chủ & Giới thiệu | Hiển thị banner, danh mục, SP bán chạy, SP mới; trang giới thiệu, liên hệ cũ | `HomeController`: `Index`, `About`, `Contact` | Công khai | `HomeController.cs:40-186` |
| Tìm kiếm & Sản phẩm | Danh sách SP (lọc danh mục, từ khóa `q`, sắp xếp, phân trang 9 SP/trang), chi tiết SP, gợi ý tìm kiếm JSON (tối đa 12 SP) | `SanPhamController`: `Index`, `ChiTiet(id)`, `GoiYTimKiem(q)` | Công khai | `SanPhamController.cs:10-155` |
| Giỏ hàng | Xem giỏ, thêm SP vào giỏ (Session), cập nhật số lượng, xóa SP | `GioHangController`: `Index`, `Them`, `CapNhat` (POST), `Xoa` (POST) | Công khai (Session) | `GioHangController.cs:10-101` |
| Đặt hàng | Form đặt hàng, tính phí ship theo tỉnh (15k/20k), tạo đơn + chi tiết đơn trong transaction, trang hoàn tất | `DonHangController`: `DatHang` (GET/POST), `HoanTat(id)` | Công khai (Session) | `DonHangController.cs:46-200` |
| Thanh toán MoMo | Tạo yêu cầu thanh toán MoMo Sandbox v2 (`payUrl`), trang demo QR (khi bật `MockMode`), nhận return & IPN | `PaymentController`: `MomoCreate(id)`, `MomoMock(id)`, `MomoReturn(id)`, `MomoIpn` (POST) | Công khai | `PaymentController.cs:16-144` |
| Thanh toán VNPay | Tạo URL thanh toán VNPay Sandbox HMAC-SHA512, nhận kết quả `Return` | `VnpayController`: `Create(id)`, `Return` | Công khai | `VnpayController.cs:14-114` |
| Tài khoản | Đăng nhập, đăng ký, quên mật khẩu (OTP email 6 số qua SMTP, hạn 10 phút), đăng xuất | `AccountController`: `Login`, `Register`, `ForgotPassword`, `Logout` | Công khai | `AccountController.cs:12-281` |
| Tin tức & Chính sách | Danh sách/chi tiết 4 bài viết tĩnh; trang Giao hàng, Đổi trả, Bảo mật, FAQ | `TinTucController`: `Index`, `ChiTiet(id)`; `ChinhSachController`: `GiaoHang`, `DoiTra`, `BaoMat`, `Faq` | Công khai | `TinTucController.cs:9-88`, `ChinhSachController.cs:5-30` |
| Liên hệ | Gửi form liên hệ vào bảng `LienHe` | `LienHeController`: `Index`, `Gui` (POST) | Công khai | `LienHeController.cs:8-39` |

### Phân hệ Quản trị (`[QuanTriAuthorize]`)
| Module | Chức năng chính | Controller / Action (Route) | Vai trò | Nguồn |
|---|---|---|---|---|
| Phân quyền & Tổng quan | Kiểm tra quyền `QuanTri`, thống kê tổng quan dashboard, topbar stats | `AdminController`: `Index`, `TopbarStats` | `QuanTri` | `AdminController.cs:12-89` |
| Quản lý Danh mục | Xem danh sách, tạo, sửa, xóa (chặn xóa nếu còn SP) | `AdminController`: `DanhMuc`, `DanhMucTao`, `DanhMucSua`, `DanhMucXoa` | `QuanTri` | `AdminController.cs:93-202` |
| Quản lý Sản phẩm | Danh sách, xem chi tiết, thêm/sửa kèm upload ảnh, ẩn/hiện (`ConHoatDong`), xóa | `AdminController`: `SanPham`, `SanPhamXem`, `SanPhamTao`, `SanPhamSua`, `SanPhamNgung`, `SanPhamXoa` | `QuanTri` | `AdminController.cs:367-618` |
| Quản lý Phiếu nhập | Danh sách phiếu nhập, tạo phiếu nhập nhiều dòng chi tiết, xóa phiếu nhập (kiểm tra tồn) | `AdminController`: `PhieuNhap`, `PhieuNhapTao`, `PhieuNhapXoa` | `QuanTri` | `AdminController.cs:633-757` |
| Quản lý Đơn hàng | Danh sách (phân trang), xem chi tiết, cập nhật trạng thái, xóa đơn | `AdminController`: `DonHang`, `DonHangXem`, `DonHangTrangThai`, `DonHangXoa` | `QuanTri` | `AdminController.cs:763-870` |
| Quản lý Người dùng | Danh sách (phân trang), khóa/mở khóa (`ConHoatDong`), xóa tài khoản khách | `AdminController`: `QuanLyTaiKhoan`, `QuanLyTaiKhoanKhoa`, `QuanLyTaiKhoanXoa` | `QuanTri` | `AdminController.cs:280-361` |
| Quản lý Liên hệ | Danh sách, xem chi tiết (tự đánh dấu `DaDoc = true`), đếm chưa đọc, xóa | `AdminController`: `QuanLyLienHe`, `QuanLyLienHeXem`, `QuanLyLienHeXoa`, `QuanLyLienHeUnreadCount` | `QuanTri` | `AdminController.cs:208-274` |
| Thống kê & Báo cáo | Báo cáo doanh thu, nhập xuất (phân trang), xuất file Excel `.xls` (UTF-8 BOM) | `BaoCaoController`: `Index`, `XuatExcel` | `QuanTri` | `BaoCaoController.cs:13-167` |

---

## 4. Luồng nghiệp vụ trọng tâm

1. **Đặt hàng (`DonHangController.DatHang`):**
   - *Luồng chính:* Đọc giỏ hàng Session → kiểm tra ModelState → tính phí ship (`15.000đ` miền Bắc / `20.000đ` tỉnh khác) → mở transaction → kiểm tra tồn kho từng SP → tạo `DonHang` (`ChoDuyet`, `ChuaThanhToan`) + `ChiTietDonHang` (tính giá sau giảm) → `Commit` → trigger SQL `trg_SauDatHang` tự trừ `SoLuongTon` → nếu COD: xóa giỏ Session, chuyển `HoanTat`.
   - *Luồng thay thế:* Chọn `MoMo` → chuyển `Payment/MomoCreate`; chọn `ChuyenKhoan` → chuyển `Vnpay/Create`.
   - *Ngoại lệ:* Giỏ trống → redirect `/GioHang`; thiếu tồn kho → rollback, báo lỗi; **chỗ KHÔNG kiểm tra**: `SoDienThoai` không kiểm tra regex, `TinhThanh` không kiểm tra whitelist trên server (`ViewModelsForms.cs:68-77`).

2. **Thanh toán MoMo (`PaymentController` + `MomoPaymentService`):**
   - *Luồng chính:* `MomoCreate(id)` đọc đơn → ký HMAC-SHA256 gửi `POST` tới `Momo:EndpointCreate` → nhận `payUrl` và redirect sang cổng MoMo → khách thao tác → MoMo gọi `MomoIpn` (POST) và redirect về `MomoReturn(id)`.
   - *Luồng thay thế:* Khi `Momo:MockMode = true` chuyển sang `MomoMock(id)` (QR demo nội bộ).
   - *Ngoại lệ / Lỗ hổng:* `MomoReturn` kiểm tra `Momo:AutoMarkPaidOnReturn = true` nên **KHÔNG kiểm tra `resultCode` hay chữ ký**, dẫn đến bấm Hủy trên cổng MoMo vẫn đánh dấu `DaThanhToan` (`BUG_01`, `PaymentController.cs:59-88`). `MomoCreate/MomoReturn` cũng **KHÔNG kiểm tra chủ sở hữu đơn hàng**.

3. **Thanh toán VNPay (`VnpayController` + `VnpayPaymentService`):**
   - *Luồng chính:* `Create(id)` tạo tham số (`vnp_Amount * 100`, `vnp_CreateDate` UTC+7, `vnp_IpAddr` IPv4, `vnp_ReturnUrl`), sắp xếp tăng dần theo key, ký `HMACSHA512` → redirect sang `Vnpay:URL_PAY` → khách chọn ngân hàng/nhập thẻ → redirect về `Return`.
   - *Ngoại lệ / Lỗ hổng:* Hàm `Return()` **KHÔNG gọi `VnpayPaymentService.VerifyReturn(qs)`** (`BUG_02`, `VnpayController.cs:53-114`), chỉ kiểm tra `vnp_ResponseCode == "00"` → có thể giả mạo URL thành công. Khi `vnp_ResponseCode != "00"` đơn chuyển `DaHuy` nhưng `HoanTat.cshtml` vẫn hiện tiêu đề *"Đặt hàng thành công"* (`BUG_03`).

4. **Quản lý sản phẩm phía Admin (`AdminController`):**
   - *Thêm/Sửa:* Kiểm tra `[QuanTriAuthorize]`, Validate `SanPhamFormVm`, nếu có `AnhUpload` kiểm tra đuôi `.jpg, .jpeg, .png, .gif, .webp` rồi lưu vào `~/Content/SanPhamImages/`.
   - *Ẩn/Hiện & Xóa:* `SanPhamNgung` đảo `ConHoatDong`; `SanPhamXoa` xóa bản ghi (nếu chưa phát sinh khóa ngoại). **Chỗ KHÔNG kiểm tra:** `GioHangController.CapNhat` dùng `First()` thay vì `FirstOrDefault()`, dễ lỗi nếu SP bị xóa/ngừng bán khi đang nằm trong giỏ (`BUG_07`).

5. **Đăng nhập / Đăng ký / Quên mật khẩu (`AccountController`):**
   - *Đăng nhập:* Kiểm tra `Email`, `MatKhau`, kiểm tra `ConHoatDong` (`"Tài khoản đã bị khóa."`), gán `Session["MaNguoiDung"]`, `Session["HoTen"]`, `Session["VaiTro"]`.
   - *Đăng ký:* Kiểm tra trùng email, độ dài mật khẩu `4..100`, khớp xác nhận; gán mặc định `VaiTro = "KhachHang"`.
   - *Quên mật khẩu:* Sinh OTP 6 số lưu Session (hạn 10 phút), gửi email qua SMTP Gmail (`Mail:SmtpHost`), xác nhận OTP đúng thì cập nhật mật khẩu mới (>= 4 ký tự).

---

## 5. Quy tắc nghiệp vụ và ràng buộc dữ liệu

- **13 bảng trong CSDL `DoAnVatA3`** (nguồn: `sys.tables`, `sys.foreign_key_columns`):
  `NguoiDung` (`PK: MaNguoiDung`), `DanhMuc` (`PK: MaDanhMuc`), `NhaCungCap` (`PK: MaNhaCungCap`), `SanPham` (`PK: MaSanPham`, `FK: MaDanhMuc, MaNhaCungCap`), `DonHang` (`PK: MaDonHang`, `FK: MaNguoiDung`), `ChiTietDonHang` (`PK: MaChiTiet`, `FK: MaDonHang, MaSanPham`), `PhieuNhap` (`PK: MaPhieuNhap`, `FK: MaNhaCungCap, NguoiNhap`), `ChiTietPhieuNhap` (`PK: MaChiTiet`, `FK: MaPhieuNhap, MaSanPham`), `ThanhToan` (`PK: MaThanhToan`, `FK: MaDonHang`), `GioHang` (`PK: MaGioHang`, `FK: MaNguoiDung, MaSanPham`), `DanhGiaSanPham` (`PK: MaDanhGia`, `FK: MaNguoiDung, MaSanPham`), `LienHe` (`PK: MaLienHe`), `Banner` (`PK: MaBanner`).
- **Ràng buộc `CHECK` & `UNIQUE`** (nguồn: `sys.check_constraints`, `sys.indexes`):
  - `UNIQUE`: `NguoiDung(Email)`, `DonHang(MaDon)`, `PhieuNhap(MaPhieu)`, `GioHang(UQ_GioHang)`, `DanhGiaSanPham(UQ_DanhGia)`.
  - `CHECK`: `NguoiDung.VaiTro IN ('KhachHang','QuanTri')`; `SanPham.PhanTramGiam BETWEEN 0 AND 100`; `SanPham.SoLuongTon >= 0`; `ChiTietDonHang.SoLuong > 0`; `ChiTietPhieuNhap.SoLuong > 0`; `GioHang.SoLuong > 0`; `DanhGiaSanPham.SoSao BETWEEN 1 AND 5`; `DonHang.TrangThai IN ('ChoDuyet','DaXacNhan','DangGiao','DaGiao','DaHuy')`; `DonHang.HinhThucThanhToan IN ('TienMat','ChuyenKhoan','MoMo')`; `DonHang.TrangThaiThanhToan IN ('ChuaThanhToan','DaThanhToan')`.
- **Triggers tồn kho** (nguồn: `sys.triggers` trên DB `DoAnVatA3`):
  - `trg_SauNhapKho` (`AFTER INSERT` trên `ChiTietPhieuNhap`): cộng `SoLuongTon` vào `SanPham`.
  - `trg_SauDatHang` (`AFTER INSERT` trên `ChiTietDonHang`): trừ `SoLuongTon` ở `SanPham`.
  - `trg_HuyDonHang` (`AFTER UPDATE` trên `DonHang`, khi `UPDATE(TrangThai)`): hoàn lại `SoLuongTon` khi hủy đơn.
- **Quy tắc nghiệp vụ khác:**
  - Mật khẩu tối thiểu `4`, tối đa `100` ký tự (`ViewModelsForms.cs:30,51`).
  - Phí vận chuyển: `15.000đ` cho 21 tỉnh miền Bắc, `20.000đ` cho các tỉnh còn lại (`DonHangController.cs:25-34`).
  - Không có chức năng mã giảm giá/voucher (chỉ có `PhanTramGiam` trên từng sản phẩm).
  - **Lưu trữ giỏ hàng:** Lưu trong **ASP.NET Session** thông qua `GioHangSessionHelper` (`Helpers/GioHangSessionHelper.cs`); bảng `GioHang` có trong DB nhưng web đang dùng Session.

---

## 6. Yêu cầu phi chức năng thấy được trong code

| Yêu cầu | Hiện trạng ghi nhận trong code | Nguồn |
|---|---|---|
| Băm mật khẩu | Đăng ký/đổi mật khẩu lưu **plain-text** (`MatKhau = model.MatKhau`); khi đăng nhập kiểm tra so sánh chuỗi trực tiếp trước, sau đó mới fallback `Crypto.VerifyHashedPassword` | `AccountController.cs:57-71,110,223` |
| Chống SQL Injection | Dùng **Entity Framework 6 LINQ** (truy vấn tham số hóa), không ghép chuỗi SQL thô | `Controllers/*.cs` |
| Chống XSS | Razor `@(...)` tự động HTML-encode khi render; không dùng `@Html.Raw` cho dữ liệu người dùng nhập | `Views/**/*.cshtml` |
| Chống CSRF | Có `[ValidateAntiForgeryToken]` ở các action POST chính (`DatHang`, `CapNhat`, `Xoa`, `Login`, `Register`, các action POST trong `AdminController`); **chưa có** trên `GioHang/Them` (dùng HTTP GET) | `GioHangController.cs:18,74,94`, `DonHangController.cs:85` |
| Kiểm tra quyền (IDOR) | Phân hệ Admin dùng `[QuanTriAuthorize]`; `HoanTat`, `MomoCreate`, `MomoReturn`, `Vnpay/Create` nhận `int id` công khai, **không kiểm tra `MaNguoiDung`** | `DonHangController.cs:189`, `PaymentController.cs:16,51` |
| Upload file | Kiểm tra phần mở rộng ảnh (`.jpg`, `.jpeg`, `.png`, `.gif`, `.webp`), đổi tên theo timestamp + GUID trước khi lưu `~/Content/SanPhamImages/` | `AdminController.cs` |
| Responsive | Dùng Bootstrap 5.2.3 + viewport meta tag + `Content/mobile.css` (`@media (max-width: 767.98px)`) nạp cuối `_Layout.cshtml` và `_LayoutAdmin.cshtml` | `_Layout.cshtml:25,32`, `Content/mobile.css` |
| Phân trang | `SanPham/Index` (9 SP/trang), `Admin/DonHang`, `Admin/QuanLyTaiKhoan`, `BaoCao/Index` | `SanPhamController.cs`, `AdminController.cs`, `BaoCaoController.cs` |
| Thông báo lỗi | Dùng `ModelState` + `ValidationMessageFor` và `TempData["Msg"]` / `TempData["Err"]` | `Views/**/*.cshtml` |

---

## 7. Bộ kiểm thử (từ `BaoCao_TestCase_v4.xlsx` và dự án Katalon)

### 7.1. Thống kê theo Module (Tổng = 135 TC trong Excel v4)

| Module | Số TC | Rất cao | Cao | Trung bình | Thấp | Tự động | Bán tự động | Thủ công | Người thực hiện |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---|
| Admin - Phân quyền | 6 | 4 | 2 | 0 | 0 | 6 | 0 | 0 | Hà Anh |
| Admin - Sản phẩm | 13 | 0 | 8 | 5 | 0 | 13 | 0 | 0 | Hà Anh |
| Admin - Danh mục | 3 | 0 | 1 | 2 | 0 | 3 | 0 | 0 | Hà Anh |
| Admin - Đơn hàng | 10 | 3 | 3 | 3 | 1 | 10 | 0 | 0 | Hà Anh |
| Admin - Người dùng | 4 | 0 | 4 | 0 | 0 | 4 | 0 | 0 | Hà Anh |
| Admin - Thống kê | 1 | 0 | 0 | 1 | 0 | 0 | 0 | 1 | Hà Anh |
| Admin - Liên hệ | 2 | 0 | 0 | 0 | 2 | 2 | 0 | 0 | Hà Anh |
| Admin - Phiếu nhập | 3 | 0 | 0 | 3 | 0 | 3 | 0 | 0 | Hà Anh |
| Khách hàng - Tài khoản | 16 | 2 | 7 | 7 | 0 | 15 | 0 | 1 | Hà Anh |
| Khách hàng - Tìm kiếm | 7 | 0 | 1 | 4 | 2 | 7 | 0 | 0 | Hà Anh |
| Khách hàng - Sản phẩm | 6 | 0 | 1 | 2 | 3 | 6 | 0 | 0 | Hà Anh |
| Khách hàng - Liên hệ | 3 | 0 | 0 | 2 | 1 | 3 | 0 | 0 | Hồng Hà |
| Khách hàng - Tin tức | 2 | 0 | 0 | 0 | 2 | 2 | 0 | 0 | Hồng Hà |
| Khách hàng - Giỏ hàng | 18 | 5 | 9 | 4 | 0 | 18 | 0 | 0 | Hồng Hà |
| Khách hàng - Đặt hàng | 25 | 4 | 8 | 12 | 1 | 25 | 0 | 0 | Hồng Hà |
| Khách hàng - MoMo | 5 | 3 | 2 | 0 | 0 | 3 | 1 | 1 | Hồng Hà |
| Tồn kho | 2 | 2 | 0 | 0 | 0 | 2 | 0 | 0 | Hồng Hà |
| Khách hàng - VNPay | 4 | 4 | 0 | 0 | 0 | 3 | 1 | 0 | Hồng Hà |
| Bảo mật | 4 | 1 | 3 | 0 | 0 | 4 | 0 | 0 | Hồng Hà |
| UI / Responsive | 1 | 0 | 0 | 1 | 0 | 1 | 0 | 0 | Hồng Hà |
| **TỔNG CỘNG** | **135** | **28** | **49** | **46** | **12** | **130** | **2** | **3** | **Hà Anh: 71 · Hồng Hà: 64** |

*(Ghi chú: Ngoài 135 TC gốc trong `BaoCao_TestCase_v4.xlsx`, thư mục `Test Cases/` hiện có thêm các TC mới bổ sung sau đó cho Mua ngay, Mobile Responsive, Đăng xuất và bộ thẻ VNPay/MoMo).*

### 7.2. Test Suite và Test Suite Collection
Nguồn: `D:\test_case\KiemThu_DoAnVat\Test Suites\*.ts`

| Tên | Loại | Số TC | Thứ tự chạy / Phạm vi |
|---|---|---:|---|
| `TSC_All.ts` | Test Suite Collection | 4 suites | Chạy tuần tự (`SEQUENTIAL`, Chrome, profile `default`): `TS_Admin` → `TS_KhachHang` → `TS_ThanhToan` → `TS_BaoMat` |
| `TS_Smoke.ts` | Test Suite | 10 | Kiểm thử khói các luồng cốt lõi (`TC_DN_01`, `TC_DN_02`, `TC_DN_08`, `TC_TK_01`, `TC_GH_01`, `TC_GH_06`, `TC_DH_01`, `TC_DH_06`, `TC_AD_PQ_01`, `TC_AD_DH_02`) |
| `TS_Admin.ts` | Test Suite | 38 | Nhóm Admin (Phân quyền, Sản phẩm, Danh mục, Đơn hàng, Người dùng, Liên hệ, Phiếu nhập) |
| `TS_KhachHang.ts` | Test Suite | 81 | Nhóm Khách hàng (Đăng nhập/Đăng ký/Quên MK, Tìm kiếm, Sản phẩm, Giỏ hàng, Đặt hàng, Liên hệ, Tin tức, Tồn kho) |
| `TS_ThanhToan.ts` | Test Suite | 8 | Nhóm MoMo & VNPay (`TC_DH_08`, `TC_MM_01, 02, 04`, `TC_VNP_01..04`) |
| `TS_BaoMat.ts` | Test Suite | 5 | Nhóm Bảo mật & UI (`TC_BM_01..05`) |
| `TS_Regression.ts` | Test Suite | 132 | Hồi quy toàn hệ thống (trừ 3 TC thủ công) |

### 7.3. Ma trận truy vết (Module → Danh sách ID TC)
Nguồn: `BaoCao_TestCase_v4.xlsx` (sheet `TestCase_Admin`, `TestCase_KhachHang`)

| Module | Danh sách ID TC |
|---|---|
| Admin - Phân quyền (6) | `TC_DN_02`, `TC_DN_04`, `TC_DN_08`, `TC_AD_PQ_01`, `TC_AD_PQ_02`, `TC_AD_PQ_03` |
| Admin - Sản phẩm (13) | `TC_AD_SP_01` .. `TC_AD_SP_13` |
| Admin - Danh mục (3) | `TC_AD_DM_01`, `TC_AD_DM_02`, `TC_AD_DM_03` |
| Admin - Đơn hàng (10) | `TC_AD_DH_01` .. `TC_AD_DH_10` |
| Admin - Người dùng (4) | `TC_AD_ND_01` .. `TC_AD_ND_04` |
| Admin - Thống kê (1) | `TC_AD_TK_01` |
| Admin - Liên hệ (2) | `TC_AD_LH_01`, `TC_AD_LH_02` |
| Admin - Phiếu nhập (3) | `TC_AD_PN_01`, `TC_AD_PN_02`, `TC_AD_PN_03` |
| Khách hàng - Tài khoản (16) | `TC_DN_01`, `TC_DN_03`, `TC_DN_05`..`07`, `TC_KH_DK_01`..`07`, `TC_KH_TK_01`..`04` |
| Khách hàng - Tìm kiếm (7) | `TC_TK_01` .. `TC_TK_07` |
| Khách hàng - Sản phẩm (6) | `TC_KH_SP_01` .. `TC_KH_SP_06` |
| Khách hàng - Liên hệ (3) | `TC_KH_LH_01` .. `TC_KH_LH_03` |
| Khách hàng - Tin tức (2) | `TC_KH_TT_01`, `TC_KH_TT_02` |
| Khách hàng - Giỏ hàng (18) | `TC_GH_01` .. `TC_GH_07`, `TC_GH_07B`, `TC_GH_08` .. `TC_GH_17` |
| Khách hàng - Đặt hàng (25) | `TC_DH_01` .. `TC_DH_07`, `TC_DH_09` .. `TC_DH_26` |
| Khách hàng - MoMo (5) | `TC_DH_08`, `TC_MM_01` .. `TC_MM_04` |
| Tồn kho (2) | `TC_TON_01`, `TC_TON_02` |
| Khách hàng - VNPay (4) | `TC_VNP_01` .. `TC_VNP_04` |
| Bảo mật (4) | `TC_BM_01` .. `TC_BM_04` |
| UI / Responsive (1) | `TC_BM_05` |

### 7.4. Danh sách TC Bán tự động và Thủ công
Nguồn: `BaoCao_TestCase_v4.xlsx` (sheet `KeHoachKatalon`)

| ID TC | Module | Hình thức | Lý do |
|---|---|---|---|
| `TC_AD_TK_01` | Admin - Thống kê | Thủ công | Kiểm tra file Excel tải về bằng tay |
| `TC_KH_TK_03` | Khách hàng - Tài khoản | Thủ công | Phụ thuộc gửi email OTP qua SMTP thật |
| `TC_MM_03` | Khách hàng - MoMo | Thủ công | Cần cấu hình `SecretKey` / `SkipSignature` để test IPN |
| `TC_MM_04` | Khách hàng - MoMo | Bán tự động | Mở tới cổng sandbox MoMo, cần thao tác tay |
| `TC_VNP_03` | Khách hàng - VNPay | Bán tự động | Mở tới cổng sandbox VNPay, cần thao tác nhập thẻ tay |

### 7.5. Keyword, Object Repository, Data File, Test Listener
- **Custom Keyword:** `Keywords/vn/doanvat/WebHelpers.groovy` — cung cấp hàm dùng chung `openAndGo`, `login`, `loginAdmin`, `addToCart`, `fillShipping`, `changeOrderStatus`, `createOrderCash`, `createOrderMomo`, `resetStock`, `setNumberField`.
- **Test Listener:** `Test Listeners/TL_Screenshot.groovy` — tự động chụp màn hình vào `Reports/Screenshots/<id>.png` khi TC `FAILED`/`ERROR` và đóng trình duyệt (`@AfterTestCase`).
- **Data File:** `Data Files/BoundaryData.csv` & `BoundaryData.dat` — dữ liệu kiểm thử biên độ dài các trường `DiaChiGiao` (255/256), `GhiChu` (500/501), `TenKhachHang` (100/101), `SoDienThoai` (15/16).
- **Object Repository** (`D:\test_case\KiemThu_DoAnVat\Object Repository`, 42 object chia 11 thư mục):
  - `Page_Trang ch  n vt ngon` (6): điều hướng menu, tìm kiếm trang chủ.
  - `Page_Sn phm  n vt ngon` (4): chọn sản phẩm, bộ lọc danh sách SP.
  - `Page_Bnh Bng Lan Hura 25g  n vt ngon` (2), `Page_Bnh cosy  n vt ngon` (4), `Page_Bnh danisa 908g  n vt ngon` (2): các đối tượng trên trang chi tiết SP.
  - `Page_Gi hng  n vt ngon` (4): ô số lượng, cập nhật, xóa, nút đặt hàng.
  - `Page_t hng  n vt ngon` (12): các trường form đặt hàng, phí ship, nút xác nhận.
  - `Page_t hng thnh cng  n vt ngon` (1), `Page_Thanh ton MoMo thnh cng  n vt ngon` (1): kiểm tra kết quả hoàn tất.
  - `Page_Cng thanh ton MoMo` (2): nút quay lại / hủy giao dịch trên cổng MoMo.
  - `Page_ng nhp  n vt ngon` (4): ô email, mật khẩu, nút đăng nhập.
- **TC dùng Data Binding:** `TC_DH_11` (`Scripts/Đặt hàng/TC_DH_11/ScriptTC_DH_11.groovy:13` gọi `findTestData('BoundaryData')`).

---

## 8. Bug và lỗi đã biết

### 8.1. Danh sách Bug (`BaoCao_TestCase_v4.xlsx`, sheet `DanhSachBug`)

| Mã Bug | Mô tả ngắn | Mức độ | Module | TC liên quan | Nguồn lỗi | Trạng thái |
|---|---|---|---|---|---|---|
| `BUG_01` | `MomoReturn` tự đánh dấu `DaThanhToan` khi `AutoMarkPaidOnReturn=true`, không kiểm tra `resultCode`, bấm Hủy vẫn báo thành công | Rất cao | MoMo | `TC_DH_08`, `TC_MM_01` | **Lỗi Web** (`PaymentController.cs:59-88`, `Web.config:24`) | Chưa chạy |
| `BUG_02` | `VnpayController.Return` không gọi `VerifyReturn(qs)`, có thể giả mạo `vnp_ResponseCode=00` qua URL | Rất cao | VNPay | `TC_VNP_02`, `TC_VNP_04` | **Lỗi Web** (`VnpayController.cs:53-114`) | Chưa chạy |
| `BUG_03` | `HoanTat` khi VNPay thất bại/hủy vẫn hiển thị *"Đặt hàng thành công"* | Cao | VNPay | `TC_VNP_01` | **Lỗi Web** (`HoanTat.cshtml:6-29`) | Chưa chạy |
| `BUG_04` | Rủi ro thiết kế: logic trừ/hoàn kho nằm ở trigger SQL, không có trong code C# | Trung bình | Tồn kho / ĐH | `TC_AD_DH_03`, `TC_TON_01`, `TC_TON_02` | **Lỗi Web / Thiết kế** (`DonHangController.cs:112-164`, `sys.triggers`) | Đã kiểm tra DB (trigger đang bật) |
| `BUG_05` | `SoDienThoai` không kiểm tra định dạng; `TinhThanh` không kiểm tra whitelist server | Trung bình | Đặt hàng | `TC_DH_09`, `TC_DH_23` | **Lỗi Web** (`ViewModelsForms.cs:68-77`) | Chưa chạy |
| `BUG_06` | IDOR: `HoanTat`, `MomoCreate`, `MomoReturn`, `Vnpay/Create` truy cập theo `id` tuần tự không kiểm tra chủ đơn | Cao | Bảo mật | `TC_BM_01` | **Lỗi Web** (`DonHangController.cs:189`, `PaymentController.cs:16,51`, `VnpayController.cs:14`) | Chưa chạy |
| `BUG_07` | `GioHang/CapNhat` dùng `First()` gây crash nếu SP bị xóa/ngừng bán | Trung bình | Giỏ hàng / Admin SP | `TC_GH_10`, `TC_AD_SP_13` | **Lỗi Web** (`GioHangController.cs:84`) | Chưa chạy |
| `BUG_08` | Cột Đơn giá ở giỏ hiển thị giá gốc trong khi Thành tiền đã trừ giảm giá | Trung bình | Giỏ hàng | `TC_GH_02` | **Lỗi Web** (`Views/GioHang/Index.cshtml:40,50`) | Chưa chạy |
| `BUG_09` | Object `textarea_GhiChu` trong Katalon sai ID (`#GhiChu` thay vì `#oGhiChu`) | Thấp | Đặt hàng | `TC_DH_01..03` | **Lỗi Script/Object** (`DatHang.cshtml:101`) | Đã sửa trong Katalon |

### 8.2. Các TC "Dự kiến FAIL" trong Ghi chú (`BaoCao_TestCase_v4.xlsx`)
- `TC_AD_SP_13` (`BUG_07`), `TC_AD_DH_05` (code chỉ check mảng hợp lệ, không check state machine), `TC_AD_DH_06` (không chặn chuyển `DaHuy` → `DaGiao`), `TC_GH_02` (`BUG_08`), `TC_GH_10` (`BUG_07`), `TC_DH_08` (`BUG_01`), `TC_DH_09` (`BUG_05`), `TC_DH_23` (`BUG_05`), `TC_MM_01` (`BUG_01`), `TC_VNP_01` (`BUG_03`), `TC_VNP_02` (`BUG_02`), `TC_VNP_04` (`BUG_02`), `TC_BM_01` (`BUG_06`).

---

## 9. Môi trường

| Thành phần | Phiên bản / Thông số | Nguồn |
|---|---|---|
| Katalon Studio | Katalon Studio Enterprise **11.7.0** | `KiemThu_DoAnVat.prj:7-12`, `README.md:6` |
| Trình duyệt Chrome | **158.0.8127.108** | `chrome.exe` trên máy |
| ChromeDriver / WebDriver | **CẦN XÁC NHẬN** (Katalon tự quản lý driver đi kèm bản 11.7.0, thư mục `Drivers/` trống) | `D:\test_case\KiemThu_DoAnVat\Drivers` |
| Java / Groovy | **CẦN XÁC NHẬN** (`java` không có trong PATH hệ thống; dùng JRE/Groovy tích hợp của Katalon 11.7.0) | Kiểm tra CLI hệ thống |
| SQL Server LocalDB | **Microsoft SQL Server 2025 Express (17.0.4025.3 - X64)**, `(localdb)\MSSQLLocalDB` | `SELECT @@VERSION` |
| Hệ điều hành | **Microsoft Windows 11 Home Single Language** | `Win32_OperatingSystem` |

**Tài khoản demo (không ghi mật khẩu):**
- Quản trị viên (`QuanTri`): `admin@doanvat.vn` (bảng `dbo.NguoiDung`).
- Khách hàng (`KhachHang`): `an@gmail.com`, `khachtest@doanvat.vn` (bảng `dbo.NguoiDung`, `TestCase_KhachHang`).

---

## 10. Nhóm và Git

### 10.1. Danh sách nhánh và `git shortlog -sn --all`
Nguồn: `git branch -a`, `git shortlog -sn --all` tại `D:\test_case\KiemThu_DoAnVat`:
- **Tổng commit theo tác giả (`--all`):** `Yume - Dev` (5), `yumereiuwu` (2), `LeManhnek` (1), `Nguyễn Huy Hoàng` (1), `Nguyễn Thùy Dung` (1).
- **Các nhánh trên GitHub & người phụ trách:**
  - `main` (local & `origin/main`): tích hợp code demo web (`d452aa5`) và dự án Katalon (`c2419c3`).
  - `origin/Huy_Hoang_Backend`: **Nguyễn Huy Hoàng** — phụ trách Backend.
  - `origin/Manh_FontEnd`: **Lê Xuân Mạnh** (`LeManhnek`) — commit `0098920` thêm toàn bộ `Content/`, `Scripts/`, `Views/`, `HinhAnh/` (Frontend).
  - `origin/Dung_Database`: **Nguyễn Thùy Dung** — commit `ce7a7ad` thêm `DoAnVatA3_Full.sql` (Database).
  - `Ha_Anh_tester` / `origin/Ha_Anh_tester`: **Nguyễn Hà Anh** — phụ trách Kiểm thử (71 TC trong `PHAN_CONG.md`).
  - `Hong_Ha_Kiem_Thu` / `origin/Hong_Ha_Kiem_Thu`: **Nguyễn Hồng Hà** — phụ trách Kiểm thử (64 TC trong `PHAN_CONG.md`).

### 10.2. Phân công web & thành viên thứ năm
- **3 bạn làm web** (suy từ tên nhánh và `git show --stat`):
  - **Nguyễn Huy Hoàng** (`Huy_Hoang_Backend`): Backend (`Controllers/`, `Models/`, `Services/`, `Filters/` — **CẦN XÁC NHẬN** chi tiết các commit merge từ `Yume - Dev` / `yumereiuwu` vì git log trên nhánh `Huy_Hoang_Backend` chưa có commit code riêng tách biệt).
  - **Lê Xuân Mạnh** (`Manh_FontEnd`): Frontend (`Views/`, `Content/`, `Scripts/`, `HinhAnh/` — xác nhận từ commit `0098920`).
  - **Nguyễn Thùy Dung** (`Dung_Database`): Database (`DoAnVatA3_Full.sql` — xác nhận từ commit `ce7a7ad`).
- **Thành viên thứ năm:** Nhóm có **5 thành viên** được liệt kê trong `Views/Home/About.cshtml:33-39` gồm: Nguyễn Huy Hoàng, Nguyễn Hồng Hà, Nguyễn Thùy Dung, Lê Xuân Mạnh, và **Nguyễn Hà Anh** (`Ha_Anh_tester` — phụ trách Kiểm thử cùng Nguyễn Hồng Hà theo `PHAN_CONG.md`). *(Lưu ý: `HinhAnh/AvatarTV/` có file `HoangAnhTuan.png` và `Phatsouna.png` — **CẦN XÁC NHẬN** nếu đây là dữ liệu mẫu từ đồ án/tài liệu khác).*
