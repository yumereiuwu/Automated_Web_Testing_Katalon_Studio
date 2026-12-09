# PHÂN TÍCH LỖI LẦN CHẠY `TS_Regression` (09/12/2026 19:11)

## 1. Thông tin lần chạy được chọn
- **Thư mục báo cáo:** `D:\test_case\KiemThu_DoAnVat\Reports\20261209_191123\TS_Regression\20261209_191123`
- **Lý do chọn:** Trong `Reports/` có hai thư mục gần nhau là `20261209_191113` và `20261209_191123`. Thư mục `20261209_191123` chứa đầy đủ `JUnit_Report.xml`, `20261209_191123.csv` và 23 ảnh chụp lỗi trong `Reports/Screenshots/`, khớp chính xác số liệu: **144 TC** (`117 Passed`, `24 Failed`, `3 Error`, thời gian chạy `1438.602s`).

---

## 2. Chi tiết 27 Test Case Failed / Error

> **Quy ước phân loại:**  
> - **A:** Lỗi website thật  
> - **B:** Lỗi script  
> - **C:** Lỗi dữ liệu / môi trường  
> - **D:** Hạn chế cổng thanh toán sandbox

| ID | Trạng thái | Bước lỗi (file:dòng) | Thông báo lỗi (tóm tắt) | Ảnh chụp | Nguyên nhân | Loại | Độ chắc chắn | Đề xuất sửa (chưa sửa) |
|---|---|---|---|---|---|---|---|---|
| `TC_AD_PQ_03` | FAILED | `ScriptTC_AD_PQ_03.groovy:19` | URL thực tế là `/Admin`, không khớp `.*/Account/Login.*` | `Test_Cases_Admin_TC_AD_PQ_03.png` | Sau `loginAdmin()`, lệnh `Logout` và vào lại `/Admin` chạy quá nhanh hoặc redirect login chưa hoàn tất trước đó | **B** | TB (`CẦN XÁC NHẬN`) | Thêm chờ sau `loginAdmin()` và xác nhận `Logout` xong mới vào `/Admin` |
| `TC_AD_SP_04` | FAILED | `ScriptTC_AD_SP_04.groovy:29` | Không thấy chữ `'Chỉ cho phép ảnh .jpg, .jpeg, .png, .gif, .webp'` | `Test_Cases_Admin_TC_AD_SP_04.png` | Ảnh chụp cho thấy ô file vẫn `No file chosen` và chưa nhập giá/tồn hợp lệ | **B** | Cao | Kiểm tra đường dẫn `uploadFile` và điền `GiaBanText`, `SoLuongTon` hợp lệ trước khi submit |
| `TC_AD_SP_08` | FAILED | `ScriptTC_AD_SP_08.groovy:30` | Chữ `'Đã thêm sản phẩm.'` vẫn xuất hiện trên trang | `Test_Cases_Admin_TC_AD_SP_08.png` | `SanPhamFormVm` (`ViewModelsForms.cs:128`) thiếu `[Range(0, ...)]` cho `GiaBan`, web vẫn lưu giá `-1000` | **A** | Cao | **Lỗi web (Cao):** Thêm `[Range(0, double.MaxValue)]` cho `GiaBan` trong `ViewModelsForms.cs` |
| `TC_AD_SP_09` | FAILED | `ScriptTC_AD_SP_09.groovy:24` | `org.openqa.selenium.TimeoutException` (`308.6s`) | `Test_Cases_Admin_TC_AD_SP_09.png` | `SanPhamFormVm` (`ViewModelsForms.cs:130`) thiếu `[Range(0, 100)]` cho `PhanTramGiam`, gửi `101` gây lỗi khi `db.SaveChanges()` (`AdminController.cs:495`) | **A** | Cao | **Lỗi web (TB):** Thêm `[Range(0, 100)]` cho `PhanTramGiam` và bắt lỗi `DbUpdateException` |
| `TC_AD_SP_10` | FAILED | `ScriptTC_AD_SP_10.groovy:16` | `org.openqa.selenium.TimeoutException` (`210.2s`) tại `openAndGo('/')` | `Test_Cases_Admin_TC_AD_SP_10.png` | IIS Express vừa bị chậm/treo tạm thời do ảnh hưởng từ `TC_AD_SP_09` ngay trước đó | **C** | Cao | Khởi động lại IIS Express sạch và chạy độc lập hoặc chạy sau khi sửa `TC_AD_SP_09` |
| `TC_BM_01_IDOR_HOAN_TAT` | FAILED | `ScriptTC_BM_01_IDOR_HOAN_TAT.groovy:10` | Chữ `'Mã đơn:'` vẫn xuất hiện khi chưa đăng nhập | `Test_Cases_B_o_m_t_TC_BM_01_IDOR_HOAN_TAT.png` | `DonHangController.HoanTat(int id)` (`DonHangController.cs:189-199`) không kiểm tra chủ đơn (`Session["MaNguoiDung"]`) | **A** | Cao | **Lỗi web (Cao):** Kiểm tra quyền sở hữu đơn hoặc token bảo mật trong `HoanTat` |
| `TC_BM_03_XSS_GHI_CHU` | FAILED | `ScriptTC_BM_03_XSS_GHI_CHU.groovy:16` | Không tới `/DonHang/HoanTat`, dừng ở `/DonHang/DatHang` | `Test_Cases_B_o_m_t_TC_BM_03_XSS_GHI_CHU.png` | ASP.NET MVC ném `HttpRequestValidationException` (trang lỗi 500 vàng) khi có `<script>`, còn script lại mong đợi tới `HoanTat` | **B** | Cao | Sửa assert của script: xác nhận không có `alert(1)` hoặc nhận thông báo chặn hợp lệ |
| `TC_GH_07B_THEM_VUOT_TON_SERVER` | FAILED | `WebHelpers.groovy:103` | `resetStock(27, 4)`: không tìm thấy `//*[@id = 'SoLuongTon']` | `Test_Cases_Gi__H_ng_TC_GH_07B_THEM_VUOT_TON_SERVER.png` | `loginAdmin()` thoát trước khi POST login redirect về `/Admin`, ghi đè URL `/Admin/SanPhamSua/27` | **B** | Cao | Trong `WebHelpers.loginAdmin()`, chờ URL chứa `/Admin` rồi mới điều hướng tiếp |
| `TC_GH_07_THEM_VUOT_TON` | FAILED | `WebHelpers.groovy:103` | `resetStock(27, 4)`: không tìm thấy `//*[@id = 'SoLuongTon']` | `Test_Cases_Gi__H_ng_TC_GH_07_THEM_VUOT_TON.png` | Giống `TC_GH_07B`: race condition trong `WebHelpers.loginAdmin()` | **B** | Cao | Sửa `WebHelpers.loginAdmin()` chờ chuyển hướng xong |
| `TC_GH_09_THEM_TRUNG_VUOT_TON` | FAILED | `ScriptTC_GH_09_THEM_TRUNG_VUOT_TON.groovy:13` | Không thấy chữ `'Số lượng trong giỏ vượt tồn kho'` | `Test_Cases_Gi__H_ng_TC_GH_09_THEM_TRUNG_VUOT_TON.png` | Do `TC_GH_07`/`07B` fail ở `resetStock(27, 4)`, tồn kho SP 27 vẫn là `20` nên thêm `3+3=6` không vượt tồn | **C** | Cao | Tự gọi `resetStock(27, 4)` ở đầu `TC_GH_09` (sau khi sửa `loginAdmin()`) |
| `TC_GH_13` | FAILED | `ScriptTC_GH_13.groovy:14` (`WebHelpers:103`) | `resetStock(27, 4)`: không tìm thấy `//*[@id = 'SoLuongTon']` | `Test_Cases_Gi__H_ng_TC_GH_13.png` | Race condition trong `WebHelpers.loginAdmin()` | **B** | Cao | Sửa `WebHelpers.loginAdmin()` |
| `TC_DH_01_TIEN_MAT_SUCESS` | FAILED | `WebHelpers.groovy:44` | URL thực tế là `/SanPham/ChiTiet/24`, không khớp `.*/GioHang.*` | `Test_Cases___t_h_ng_TC_DH_01_TIEN_MAT_SUCESS.png` | Trong `addToCart`, redirect từ `/GioHang/Them` về `ChiTiet/24` chậm hơn `waitForPageLoad`, kéo trình duyệt khỏi `/GioHang` | **B** | TB (`CẦN XÁC NHẬN`) | Thêm `WebUI.delay(1)` hoặc kiểm tra tồn kho SP 24 trước khi gọi `navigateToUrl('/GioHang')` |
| `TC_DH_02_TRONG_DIA_CHI` | FAILED | `ScriptTC_DH_02...` | Không thấy chữ `'Nhập địa chỉ giao hàng'` | `Test_Cases___t_h_ng_TC_DH_02_TRONG_DIA_CHI.png` | HTML5 `required` chặn submit ở client hoặc chuỗi thông báo lỗi thực tế khác | **B** | TB (`CẦN XÁC NHẬN`) | Tắt `noValidate` bằng JS nếu test server validation, hoặc đối chiếu đúng text HTML5/ModelState |
| `TC_DH_03_KHONG_CHON_TINH_THANH` | FAILED | `ScriptTC_DH_03...` | Không thấy chữ `'Chọn tỉnh/thành nhận hàng'` | `Test_Cases___t_h_ng_TC_DH_03_KHONG_CHON_TINH_THANH.png` | Tương tự `TC_DH_02`: HTML5 validation chặn submit hoặc khác chuỗi kỳ vọng | **B** | TB (`CẦN XÁC NHẬN`) | Kiểm tra lại thông báo hiển thị thực tế và đồng bộ assert |
| `TC_DH_08 (MoMo)` | FAILED | `Script1794407463841.groovy:47` | `NoSuchSessionException: invalid session id` ở cổng MoMo | `KHÔNG CÓ` | Phiên ChromeDriver bị ngắt/crash khi chờ hoặc tương tác cổng MoMo Sandbox | **D** | TB | Tăng ổn định driver hoặc tách test cổng MoMo sang `TS_ThanhToan` chạy riêng |
| `TC_DH_11` | ERROR | `ScriptTC_DH_11.groovy:13` | Lỗi tại `data = findTestData("BoundaryData")` | `KHÔNG CÓ` | Thiếu tiền tố thư mục `'Data Files/BoundaryData'` | **B** | Cao | Đổi thành `findTestData('Data Files/BoundaryData')` |
| `TC_DH_26` | FAILED | `ScriptTC_DH_26.groovy:25` | Không tìm thấy nút `button_Xc nhn t hng` | `Test_Cases___t_h_ng_TC_DH_26.png` | Ảnh chụp hiện **"Giỏ hàng trống"** do SP 27 hết tồn hoặc không thêm được vào giỏ | **C** | Cao | Reset tồn kho SP 27 đủ lớn trước khi chạy `TC_DH_26` |
| `TC_TON_01` | FAILED | `ScriptTC_TON_01.groovy:17` (`WebHelpers:103`) | `resetStock(27, 4)`: không tìm thấy `//*[@id = 'SoLuongTon']` | `Test_Cases___t_h_ng_TC_TON_01.png` | Race condition trong `WebHelpers.loginAdmin()` | **B** | Cao | Sửa `WebHelpers.loginAdmin()` |
| `TC_VNP_01_HUY_THANH_TOAN` | ERROR | `@AfterTestCase` (`0.011s`) | `Cannot take screenshot` ngay lúc khởi tạo | `KHÔNG CÓ` | Lỗi khởi tạo trình duyệt/driver trước khi thực hiện bước đầu tiên | **C** | TB (`CẦN XÁC NHẬN`) | Kiểm tra `execution0.log` chi tiết và chạy lại đơn lẻ |
| `TC_VNP_03` | ERROR | `@AfterTestCase` (`0.006s`) | `Cannot take screenshot` ngay lúc khởi tạo | `KHÔNG CÓ` | Tương tự `TC_VNP_01`: lỗi khởi tạo ChromeDriver ngay đầu TC | **C** | TB (`CẦN XÁC NHẬN`) | Chạy lại đơn lẻ trên `TS_ThanhToan` |
| `TC_DN_09_DANG_XUAT` | FAILED | `ScriptTC_DN_09_DANG_XUAT.groovy:15` | Không thấy chữ `'ĐĂNG NHẬP'` trên trang | `Test_Cases___ng_nh_p_TC_DN_09_DANG_XUAT.png` | `login()` và `/Account/Logout` chuyển hướng quá nhanh, trang chưa kịp tải xong phần header | **B** | TB | Thêm `WebUI.delay(1)` sau `login()` và sau `Logout` |
| `TC_VNP_05_THANH_CONG_NCB` | FAILED | `ScriptTC_VNP_05...groovy:16` (`WebHelpers:152`) | Không tìm thấy nút `vnpNext` (`btnContinue`) | `Test_Cases___t_h_ng_TC_VNP_05_THANH_CONG_NCB.png` | Ảnh chụp đã sang màn hình **"Xác thực OTP"**, chứng tỏ form thẻ tự submit hoặc nút Tiếp tục đổi selector | **D** | Cao | Cập nhật `payWithVnpayNcb` kiểm tra nếu đã sang màn OTP thì bỏ qua bước bấm `vnpNext` |
| `TC_VNP_06_THE_KHONG_DU_SO_DU` | FAILED | `ScriptTC_VNP_06...groovy:16` (`WebHelpers:152`) | Không tìm thấy nút `vnpNext` | `Test_Cases___t_h_ng_TC_VNP_06_THE_KHONG_DU_SO_DU.png` | Ảnh chụp hiện `ERR_NGROK_3200` (endpoint `8494-104-28-211-55.ngrok-free.app` offline): sandbox đã từ chối thẻ và redirect về ngrok bị chết | **D** | Cao | Bật ngrok khớp `Vnpay:RETURN_BASE_URL` trong `Web.config:39` và xử lý bước `vnpNext` |
| `TC_VNP_07_THE_CHUA_KICH_HOAT` | FAILED | `ScriptTC_VNP_07...groovy:16` (`WebHelpers:152`) | Không tìm thấy nút `vnpNext` | `Test_Cases___t_h_ng_TC_VNP_07_THE_CHUA_KICH_HOAT.png` | Tương tự `TC_VNP_05`/`06`: DOM VNPay Sandbox chuyển trạng thái trước khi kịp click `vnpNext` | **D** | Cao | Cập nhật `payWithVnpayNcb` bắt lỗi/chờ chuyển trang linh hoạt |
| `TC_VNP_08_THE_BI_KHOA` | FAILED | `ScriptTC_VNP_08...groovy:16` (`WebHelpers:145`) | Không tìm thấy ô `vnpCard` (`card_number_mask`) | `Test_Cases___t_h_ng_TC_VNP_08_THE_BI_KHOA.png` | Ảnh chụp đang ở màn chọn ngân hàng ("Thẻ nội địa..."), chưa click được logo NCB (nằm dưới màn hình hoặc khác selector) | **D** | Cao | Scroll tới phần tử NCB hoặc gõ `"NCB"` vào ô `"Tìm kiếm..."` trên trang VNPay |
| `TC_VNP_09_THE_HET_HAN` | FAILED | `ScriptTC_VNP_09...groovy:16` (`WebHelpers:124`) | URL lúc kiểm tra vẫn là `/DonHang/DatHang` | `Test_Cases___t_h_ng_TC_VNP_09_THE_HET_HAN.png` | `waitForPageLoad(15)` thoát sớm trước khi form POST redirect xong sang VNPay (ảnh chụp ngay sau đó đã vào VNPay) | **B** | Cao | Thay `waitForPageLoad(15)` bằng `WebUI.delay(3)` hoặc vòng chờ URL chứa `vnpay` |
| `TC_KH_UI_01_MOBILE_RESPONSIVE` | FAILED | `ScriptTC_KH_UI_01...groovy:27` | `assert cardWidth.doubleValue() <= 200.0` thất bại | `Test_Cases_Kh_ch_h_ng_TC_KH_UI_01_MOBILE_RESPONSIVE.png` | Trên mobile 375px, trang `/SanPham` hiển thị card sản phẩm rộng hơn 200px (chưa chia lưới 2 cột nhỏ như kỳ vọng) | **A** | Cao | **Lỗi web (Thấp):** Chỉnh CSS responsive lưới sản phẩm 2 cột trên mobile hoặc điều chỉnh tiêu chí test |

### Chi tiết bước tái hiện các lỗi Loại A (Lỗi website thật)
1. **`TC_AD_SP_08` (Cao):** Vào `/Admin/SanPhamTao` → nhập tên sản phẩm, chọn danh mục → gán `GiaBan = -1000` → bấm Lưu → Web báo `"Đã thêm sản phẩm."` thay vì từ chối giá âm (`Models/ViewModelsForms.cs:128`).
2. **`TC_AD_SP_09` (TB):** Vào `/Admin/SanPhamTao` → nhập tên sản phẩm, chọn danh mục → gán `PhanTramGiam = 101` → bấm Lưu → Thiếu `[Range(0, 100)]` ở `Models/ViewModelsForms.cs:130`, đẩy xuống `db.SaveChanges()` (`AdminController.cs:495`) gây lỗi.
3. **`TC_BM_01_IDOR_HOAN_TAT` (Cao):** Không đăng nhập → mở trực tiếp `http://localhost:61445/DonHang/HoanTat/1` → Web vẫn hiển thị `Mã đơn:` của người khác (`Controllers/DonHangController.cs:189-199`).
4. **`TC_KH_UI_01_MOBILE_RESPONSIVE` (Thấp):** Mở `/SanPham` ở kích thước `375x812` → kiểm tra chiều rộng phần tử `[data-product-item="1"]` → lớn hơn `200px`.

---

## 3. Phân tích chuyên sâu luồng VNPay Sandbox (`TC_VNP_*`)

Dựa trên log và ảnh chụp trong `20261209_191123`:
- **`TC_VNP_01`, `TC_VNP_03`:** Dừng ngay bước khởi tạo trình duyệt (`0.011s` và `0.006s`, lỗi môi trường driver).
- **`TC_VNP_02_GIA_MAO_CHU_KY`, `TC_VNP_04`:** Chạy qua (Passed) vì gọi thẳng URL `/Vnpay/Return` giả lập chứ không đi qua cổng VNPay thật (xem mục cảnh báo đạt giả bên dưới).
- **`TC_VNP_09_THE_HET_HAN`:** Dừng ở bước kiểm tra URL đầu hàm `payWithVnpayNcb` (`WebHelpers.groovy:124`) do `waitForPageLoad(15)` thoát sớm khi đang từ `/DonHang/DatHang` chuyển sang VNPay (ảnh chụp đã vào màn chọn phương thức của VNPay).
- **`TC_VNP_08_THE_BI_KHOA`:** Dừng ở **bước chọn ngân hàng NCB** (`WebHelpers.groovy:133-145`). Ảnh chụp cho thấy đã mở mục *"Thẻ nội địa và tài khoản ngân hàng"*, nhưng logo `NCB` không nằm trong khung nhìn đầu tiên nên JS click không thành công, dẫn tới timeout khi tìm ô `vnpCard`.
- **`TC_VNP_05`, `TC_VNP_06`, `TC_VNP_07`:** Đã qua được bước chọn NCB và nhập xong số thẻ, tên chủ thẻ, ngày phát hành, nhưng dừng ở **bước bấm nút Tiếp tục (`vnpNext`, `WebHelpers.groovy:151-152`)**:
  - Ở `TC_VNP_05` (thẻ hợp lệ `9704198526191432198`), ảnh chụp cho thấy trình duyệt **đã tự chuyển sang màn hình "Xác thực OTP"** trước/ngay lúc tìm `vnpNext`.
  - Ở `TC_VNP_06` (thẻ không đủ số dư `9704195798459170488`), ảnh chụp hiện **`ERR_NGROK_3200`** vì sandbox đã xử lý từ chối và redirect về `Vnpay:RETURN_BASE_URL` (`https://8494-104-28-211-55.ngrok-free.app` trong `Web.config:39`) đang **offline**.
- **Đối chiếu tài liệu VNPay Sandbox hiện hành:** Bộ thẻ test NCB phổ biến trên sandbox VNPay gồm số thẻ thành công `9704198526191432198`, chủ thẻ `NGUYEN VAN A`, ngày phát hành `07/15`, mã OTP `123456` — khớp với dữ liệu trong `TC_VNP_05`.

---

## 4. Tổng hợp thống kê & Đối chiếu Bug / Đạt giả

### 4.1. Bảng tổng hợp 27 TC lỗi theo Loại (A/B/C/D) và Module

| Module | Loại A (Web) | Loại B (Script) | Loại C (Dữ liệu/MT) | Loại D (Sandbox) | Tổng lỗi |
|---|---|---|---|---|---|
| Admin | 2 (`TC_AD_SP_08`, `TC_AD_SP_09`) | 2 (`TC_AD_PQ_03`, `TC_AD_SP_04`) | 1 (`TC_AD_SP_10`) | 0 | **5** |
| Bảo mật | 1 (`TC_BM_01`) | 1 (`TC_BM_03`) | 0 | 0 | **2** |
| Giỏ Hàng | 0 | 3 (`TC_GH_07`, `TC_GH_07B`, `TC_GH_13`) | 1 (`TC_GH_09`) | 0 | **4** |
| Khách hàng (UI) | 1 (`TC_KH_UI_01`) | 0 | 0 | 0 | **1** |
| Đăng nhập | 0 | 1 (`TC_DN_09`) | 0 | 0 | **1** |
| Đặt hàng (gồm MoMo, VNPay, Tồn) | 0 | 6 (`TC_DH_01`, `02`, `03`, `11`, `TC_TON_01`, `TC_VNP_09`) | 3 (`TC_DH_26`, `TC_VNP_01`, `TC_VNP_03`) | 5 (`TC_DH_08`, `TC_VNP_05..08`) | **14** |
| **Tổng cộng** | **4** | **13** | **5** | **5** | **27** |

### 4.2. Đối chiếu 9 Bug trong sheet `DanhSachBug` (`BaoCao_TestCase_v5.xlsx`)

| ID Bug | Mô tả ngắn | Trạng thái xác minh từ lần chạy `19:11` |
|---|---|---|
| `BUG_01` | `MomoReturn` tự đánh dấu `DaThanhToan` khi bấm Hủy | **Chưa xác nhận trực tiếp** (`TC_DH_08` bị `NoSuchSessionException`; `TC_MM_01` chỉ assert yếu `'Server Error'`) |
| `BUG_02` | `VnpayController.Return` không verify chữ ký (`TC_VNP_02`, `TC_VNP_04`) | **Chưa xác nhận qua assert** (`TC_VNP_02`, `TC_VNP_04` đang Passed do chỉ kiểm tra không có `'Server Error'`) |
| `BUG_03` | `HoanTat` khi VNPay thất bại vẫn hiện đặt hàng thành công | **Chưa xác nhận** (`TC_VNP_01` bị ERROR driver ngay đầu TC) |
| `BUG_04` | Trừ/hoàn kho phụ thuộc trigger SQL | **Chưa xác nhận tự động** (`TC_TON_01` fail ở `resetStock`; `TC_AD_DH_03`, `TC_TON_02` Passed) |
| `BUG_05` | `SoDienThoai`, `TinhThanh` không kiểm tra định dạng/whitelist | **Chưa xác nhận qua assert** (`TC_DH_09`, `TC_DH_23` Passed do chỉ check không có `'Server Error'`) |
| `BUG_06` | IDOR tại `/DonHang/HoanTat/{id}` | **ĐÃ XÁC NHẬN** (`TC_BM_01_IDOR_HOAN_TAT` FAILED đúng như mô tả bug) |
| `BUG_07` | `GioHang/CapNhat` dùng `First()` gây crash khi SP ngừng bán | **Chưa xác nhận rõ** (`TC_GH_10`, `TC_AD_SP_13` Passed với assert `'Server Error'`) |
| `BUG_08` | Cột Đơn giá ở giỏ hiện giá gốc | **Chưa xác nhận** (`TC_GH_02` Passed nhưng chỉ kiểm tra không có `'Server Error'`) |
| `BUG_09` | Object `textarea_GhiChu` sai ID trong Katalon | **Đã sửa trước đó** (không còn lỗi ở `textarea_GhiChu`) |

### 4.3. Top 10 TC đang "Passed" nhưng assert yếu (nguy cơ đạt giả)

1. **`TC_VNP_02_GIA_MAO_CHU_KY`** — Chỉ kiểm tra `verifyTextNotPresent('Server Error', ...)` nên Passed dù website vẫn chấp nhận chữ ký giả (`BUG_02`).
2. **`TC_VNP_04`** — Chỉ kiểm tra `verifyTextNotPresent('Server Error', ...)`, không kiểm tra đơn hàng bị từ chối khi sai chữ ký/mã lỗi.
3. **`TC_MM_01`** — Chỉ kiểm tra không có `'Server Error'`, không kiểm tra trạng thái đơn hàng hay thông báo lỗi MoMo.
4. **`TC_MM_02`** — Tương tự `TC_MM_01`, không verify chữ ký hoặc trạng thái DB.
5. **`TC_BM_02_SQLI_TIM_KIEM`** — Chỉ kiểm tra không có `'Server Error'`, không kiểm tra việc không lộ dữ liệu nhạy cảm hay danh sách trả về rỗng.
6. **`TC_DH_09`** — Test nhập SĐT sai định dạng nhưng chỉ check không có `'Server Error'`, nên Passed dù web vẫn cho đặt hàng (`BUG_05`).
7. **`TC_DH_23`** — Test nhập tỉnh/thành ngoài whitelist nhưng chỉ check không có `'Server Error'`, bỏ lọt `BUG_05`.
8. **`TC_GH_02_SP_GIAM_GIA`** — Kiểm tra giá sản phẩm giảm giá trong giỏ nhưng chỉ check không có `'Server Error'`, bỏ lọt `BUG_08`.
9. **`TC_AD_SP_02`** — Sửa sản phẩm nhưng chỉ check không có `'Server Error'`, không kiểm tra dữ liệu mới đã lưu thành công chưa.
10. **`TC_AD_DH_01`** — Duyệt/xem đơn hàng Admin nhưng chỉ check không có `'Server Error'`, không kiểm tra trạng thái đơn hàng thực tế sau khi thao tác.
