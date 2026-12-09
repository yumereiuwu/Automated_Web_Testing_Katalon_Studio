# THÔNG TIN CHƯƠNG 3 — THIẾT KẾ BỘ KIỂM THỬ & KIỂM TRA LẠI CHƯƠNG 2

> Tài liệu chỉ đọc, tổng hợp từ `D:\test_case\KiemThu_DoAnVat`, `BaoCao_TestCase_v4.xlsx` và mã nguồn `A3_MVC_ASP`. Mọi mật khẩu/khóa đều được thay bằng `[ĐÃ ẨN]`.

---

## PHẦN A. KIỂM TRA LẠI CHƯƠNG 2

### A1. Đối chiếu số lượng Test Case & Test Suite
- **Số liệu:** `BaoCao_TestCase_v4.xlsx` có **135** ID TC; thư mục `Test Cases/` hiện có **144** file `.tc`.
- **12 TC có trong Katalon (`Test Cases/`) nhưng KHÔNG có trong Excel v4** (chưa đưa vào `TS_Regression.ts` / `TS_Admin.ts` / `TS_KhachHang.ts` / `TS_ThanhToan.ts`):

| ID TC | Mục đích (1 dòng) | Nằm trong Suite? |
|---|---|---|
| `TC_GH_18_THEM_DUNG_SO_LUONG_UI` | Nhập số lượng 3 trên UI, bấm Thêm vào giỏ, giữ nguyên trang Chi tiết | Không |
| `TC_DH_27_MUA_NGAY_CHUYEN_THANG_THANH_TOAN` | Bấm Mua ngay chuyển thẳng `/DonHang/DatHang` | Không |
| `TC_DH_28_MUA_NGAY_VUOT_TON` | Bấm Mua ngay vượt tồn giữ nguyên `ChiTiet` và báo lỗi | Không |
| `TC_KH_UI_01_MOBILE_RESPONSIVE` | Kiểm tra responsive `375x812`, menu hamburger, lưới 2 cột | Không |
| `TC_DN_09_DANG_XUAT` | Đăng xuất xóa session và hiện lại `ĐĂNG NHẬP` | Không |
| `TC_MM_05_MOMO_MUA_NGAY` | Mua ngay chọn thanh toán MoMo chuyển sang cổng QR | Không |
| `TC_MM_06_MOMO_TAO_LAI_THANH_TOAN` | Bấm Tạo lại thanh toán MoMo trên trang `HoanTat` | Không |
| `TC_VNP_05_THANH_CONG_NCB` | VNPay chọn NCB nhập thẻ thành công + OTP | Không |
| `TC_VNP_06_THE_KHONG_DU_SO_DU` | VNPay chọn NCB nhập thẻ không đủ số dư | Không |
| `TC_VNP_07_THE_CHUA_KICH_HOAT` | VNPay chọn NCB nhập thẻ chưa kích hoạt | Không |
| `TC_VNP_08_THE_BI_KHOA` | VNPay chọn NCB nhập thẻ bị khóa | Không |
| `TC_VNP_09_THE_HET_HAN` | VNPay chọn NCB nhập thẻ hết hạn | Không |

- **3 TC có trong Excel v4 nhưng KHÔNG có file `.tc` trong Katalon** (đều là TC thủ công):

| ID TC | Tên trong Excel v4 | Mục đích (1 dòng) | Nằm trong Suite? |
|---|---|---|---|
| `TC_AD_TK_01` | Xuất báo cáo Excel (Thống kê) | Kiểm tra file `.xls` tải về từ `/BaoCao/XuatExcel` bằng tay | Không |
| `TC_KH_TK_03` | Quên mật khẩu nhận OTP qua email | Kiểm tra nhận OTP 6 số qua SMTP thật | Không |
| `TC_MM_03` | MoMo IPN với chữ ký hợp lệ | Kiểm tra webhook `/Payment/MomoIpn` với `SecretKey` | Không |

- **Đối chiếu số TC trong từng Test Suite (`Test Suites/*.ts`):**
  - `TS_Smoke.ts`: **10** TC (khớp)
  - `TS_Admin.ts`: **38** TC (khớp)
  - `TS_KhachHang.ts`: **81** TC (khớp)
  - `TS_ThanhToan.ts`: **8** TC (khớp)
  - `TS_BaoMat.ts`: **5** TC (khớp)
  - `TS_Regression.ts`: **132** TC (khớp = 135 Excel − 3 thủ công)
  - `TSC_All.ts`: **Test Suite Collection** gồm 4 suite (`TS_Admin`, `TS_KhachHang`, `TS_ThanhToan`, `TS_BaoMat`), chạy tuần tự (`SEQUENTIAL`).

### A2. Rà soát mật khẩu hard-code
- **15 file** còn chứa chuỗi mật khẩu/tài khoản hard-code:
  - `Keywords/vn/doanvat/WebHelpers.groovy` (dòng 35)
  - `Scripts/Admin/TC_AD_DH_02_CHUYEN_TRANG_THAI/ScriptTC_AD_DH_02_CHUYEN_TRANG_THAI.groovy` (dòng 10)
  - `Scripts/Admin/TC_AD_DH_03_HUY_DON_HOAN_KHO/ScriptTC_AD_DH_03_HUY_DON_HOAN_KHO.groovy` (dòng 13)
  - `Scripts/Admin/TC_AD_PQ_02/ScriptTC_AD_PQ_02.groovy` (dòng 14)
  - `Scripts/Đăng nhập/TC_DN_01_USER/Script1794396894721.groovy` (dòng 31)
  - `Scripts/Đăng nhập/TC_DN_02_ADMIN/Script1794397937838.groovy` (dòng 29)
  - `Scripts/Đăng nhập/TC_DN_03_USER_SAI_MK/Script1794398358827.groovy` (dòng 29)
  - `Scripts/Đăng nhập/TC_DN_04_ADMIN_SAI_MK/Script1794398723501.groovy` (dòng 29)
  - `Scripts/Đăng nhập/TC_DN_05_TRONG_EMAIL/Script1794398971125.groovy` (dòng 27)
  - `Scripts/Đăng nhập/TC_DN_07__EMAIL_CHUA_DK/Script1794399230272.groovy` (dòng 29)
  - `Scripts/Đăng nhập/TC_DN_08_USER_VAO_ADMIN/Script1794399289599.groovy` (dòng 29)
  - `Scripts/Đăng nhập/TC_DN_09_DANG_XUAT/ScriptTC_DN_09_DANG_XUAT.groovy` (dòng 10)
  - `Scripts/Đặt hàng/TC_VNP_05_THANH_CONG_NCB/ScriptTC_VNP_05_THANH_CONG_NCB.groovy` (dòng 2, 16 — OTP test)
  - `Test Cases/Đặt hàng/TC_VNP_05_THANH_CONG_NCB.tc` (dòng 3 — mô tả OTP test)
  - `tatca_script.txt` (dòng 796, 802, 838, 879, 919, 957, 1035, 1075)
- **`Profiles/default.glbl`:** Hiện mới có 1 biến duy nhất là `baseUrl`. **Chưa có** biến nào cho tài khoản test.
- **Đề xuất biến `GlobalVariable` (chưa tạo):** `adminEmail`, `adminPassword`, `userEmail`, `userPassword`, `demoCustomerEmail`, `demoCustomerPassword`.

### A3. Xác nhận lại các điểm Chương 2
- **Cấu hình MoMo trong `Web.config` (dòng 23-25):**
  - `Momo:SkipSignature` = `false` (có tồn tại)
  - `Momo:AutoMarkPaidOnReturn` = `true`
  - `Momo:MockMode` = `false`
- **Giỏ hàng có dùng Session thật:** Xác nhận dùng `HttpSessionStateBase` với key `"GioHang"` trong `Helpers/GioHangSessionHelper.cs:9-20`.
- **21 tỉnh miền Bắc (`DonHangController.cs:25-29`):** Hà Nội, Hà Giang, Cao Bằng, Bắc Kạn, Tuyên Quang, Lào Cai, Yên Bái, Thái Nguyên, Lạng Sơn, Bắc Giang, Phú Thọ, Vĩnh Phúc, Bắc Ninh, Quảng Ninh, Hải Dương, Hải Phòng, Hưng Yên, Thái Bình, Nam Định, Ninh Bình, Hà Nam.
- **Hiện trạng 9 bug (`DanhSachBug`) & `KetQuaChay`:**
  - `BUG_01, 02, 03, 05, 06, 07, 08`: cột trạng thái ghi `"Chưa chạy"`.
  - `BUG_04`: `"Đã kiểm tra DB (trigger đang bật)"`.
  - `BUG_09`: `"Đã sửa trong Katalon"`.
  - Sheet `KetQuaChay`: **0 dòng có kết quả** (chưa điền), dù thư mục `Reports/` có 2 lần chạy thử ngày `2026-12-02` (`20261202_235144` cho `TS_Smoke` và `20261202_235451` cho `TS_Regression`).
- **Phiên bản môi trường tìm được từ log & gói Katalon (`KS-11.7.0`):**
  - Katalon Studio Enterprise: **11.7.0** (`execution.properties:218`)
  - Chrome trên máy: **158.0.8127.108** (`chrome.exe`); trong log chạy ngày `2026-12-02` là `158.0.8127.37` (`execution0.log:206`)
  - ChromeDriver tích hợp: **158.0.8127.91** (`KS-11.7.0/.../chromedriver_win32/chromedriver.exe`)
  - Java tích hợp: **OpenJDK 21.0.12+8 (Temurin)** (`KS-11.7.0/jre/bin/java.exe`)
  - Groovy tích hợp: **3.0.17 / 3.0.25** (`KS-11.7.0/.../groovy-3.0.*.jar`)

---

## PHẦN B. THÔNG TIN CHO CHƯƠNG 3

### B1. Chiến lược và kiến trúc framework

- **Sơ đồ thư mục dự án (`D:\test_case\KiemThu_DoAnVat`):**
```text
KiemThu_DoAnVat/
├── Profiles/          # Biến môi trường toàn cục (default.glbl)
├── Test Cases/        # Định nghĩa TC (.tc XML) chia 6 thư mục nghiệp vụ
├── Scripts/           # Mã nguồn Groovy tương ứng từng TC
├── Object Repository/ # 42 đối tượng UI chia 11 thư mục theo trang
├── Keywords/          # Custom Keywords dùng chung (vn/doanvat/WebHelpers.groovy)
├── Data Files/        # Dữ liệu biên (BoundaryData.csv, BoundaryData.dat)
├── Test Suites/       # 6 Test Suite (.ts) và 1 Test Suite Collection (TSC_All.ts)
├── Test Listeners/    # Hook tự động chụp ảnh lỗi & đóng browser (TL_Screenshot.groovy)
├── Include/           # Tài nguyên phụ trợ (ảnh test_img.jpg trong Include/resources/)
├── Reports/           # Kết quả chạy HTML, JUnit XML, CSV và Screenshots
└── settings/          # Cấu hình Execution, WebUI, Timeout của Katalon
```

- **Tổ chức một TC:** Metadata lưu ở `Test Cases/<Nhóm>/<ID>.tc` (XML chứa `name`, `description`, `testCaseGuid`), mã kiểm thử lưu ở `Scripts/<Nhóm>/<ID>/Script*.groovy`, đối tượng UI lấy từ `Object Repository/` hoặc tạo động bằng `TestObject` + `ConditionType.EQUALS`.
- **Danh sách Test Suite (`Test Suites/*.ts`):**

| Suite | Số TC | Tiêu chí gom nhóm | Listener / Setup |
|---|---:|---|---|
| `TS_Smoke.ts` | 10 | Luồng sống còn (đăng nhập, tìm kiếm, giỏ hàng, đặt hàng, phân quyền) | `TL_Screenshot` (`@AfterTestCase`) |
| `TS_Admin.ts` | 38 | Toàn bộ module phân hệ Quản trị | `TL_Screenshot` |
| `TS_KhachHang.ts` | 81 | Toàn bộ luồng khách hàng (tài khoản, SP, tìm kiếm, giỏ, đặt hàng, tồn kho) | `TL_Screenshot` |
| `TS_ThanhToan.ts` | 8 | Các case cổng thanh toán MoMo & VNPay | `TL_Screenshot` |
| `TS_BaoMat.ts` | 5 | Bảo mật (IDOR, SQLi, XSS, CSRF) và UI/Responsive (`TC_BM_05`) | `TL_Screenshot` |
| `TS_Regression.ts` | 132 | Toàn bộ TC tự động + bán tự động (trừ 3 TC thủ công) | `TL_Screenshot` |
| `TSC_All.ts` | 4 suites | Chạy tuần tự `TS_Admin → TS_KhachHang → TS_ThanhToan → TS_BaoMat` | Chrome, profile `default` |

- **Liên kết Profiles, Test Listener & Cấu hình timeout:**
  - `Profiles/default.glbl`: khai báo `baseUrl` (URL gốc của website AUT).
  - `settings/` & `execution.properties`: `defaultPageLoadTimeout = 30s`, `elementTimeoutInSeconds = 10s`, `smartWaitMode = false`, `selectingCapturedObjectSelectorMethod = "XPATH"`.
  - Đoạn mã `Test Listeners/TL_Screenshot.groovy` (18 dòng):
```groovy
import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

class TL_Screenshot {
	@AfterTestCase
	def afterTestCase(TestCaseContext testCaseContext) {
		try {
			if (testCaseContext.getTestCaseStatus() == 'FAILED' || testCaseContext.getTestCaseStatus() == 'ERROR') {
				String id = testCaseContext.getTestCaseId().replaceAll('[^a-zA-Z0-9_-]', '_')
				WebUI.takeScreenshot("Reports/Screenshots/${id}.png")
			}
		} catch (Exception ignored) {
		} finally {
			try { WebUI.closeBrowser() } catch (Exception ignored) {}
		}
	}
}
```
- **Chiến lược chờ phần tử (thống kê trong `Scripts/`):** `WebUI.waitForPageLoad` (**184** lần), `WebUI.delay` (**66** lần), `WebUI.waitForElementPresent` (**2** lần), `WebUI.waitForElementVisible` (**0** lần), `Thread.sleep` (**0** lần).

### B2. Custom Keyword `WebHelpers.groovy`

| Keyword | Tham số | Mục đích | Số TC gọi |
|---|---|---|---:|
| `openAndGo` | `String path` | Mở Chrome, maximize, điều hướng tới `baseUrl + path` và chờ tải trang | 112 |
| `login` | `String email, String pass` | Đăng nhập tài khoản qua `/Account/Login` | 4 |
| `loginAdmin` | *(không)* | Đăng nhập nhanh bằng tài khoản `admin@doanvat.vn` | 34 |
| `addToCart` | `int id, int sl = 1` | Gọi `/GioHang/Them` rồi mở `/GioHang` xác nhận URL | 8 |
| `fillShipping` | `ten, sdt, diaChi, tinhThanh, hinhThuc, ghiChu` | Điền toàn bộ thông tin form đặt hàng | 12 |
| `changeOrderStatus` | `int orderId, String status` | Mở `/Admin/DonHangXem/{id}` và đổi trạng thái đơn | 0 (hàm tiện ích) |
| `createOrderCash` | `spId = 24, sl = 1, tinh = 'Hà Nội'` | Thêm giỏ và đặt đơn COD hoàn chỉnh | 4 |
| `createOrderMomo` | `spId = 24, sl = 1` | Thêm giỏ và đặt đơn chuyển sang cổng MoMo | 2 |
| `resetStock` | `int id, int soLuong` | Đăng nhập Admin, sửa `SoLuongTon` sản phẩm rồi đăng xuất | 8 |
| `setNumberField` | `String id, String value` | Gán giá trị ô số bằng JS và phát sự kiện `input`/`change` | 3 |
| `payWithVnpayNcb` | `cardNo, holder, issueDate, otp` | Chọn Thẻ nội địa → NCB → nhập thẻ và OTP trên VNPay | 5 |

- **Trích đoạn `loginAdmin` & `resetStock` & `setNumberField` (`WebHelpers.groovy:33-36,94-120`):**
```groovy
	@Keyword
	def loginAdmin() {
		login('admin@doanvat.vn', '[ĐÃ ẨN]')
	}

	@Keyword
	def resetStock(int id, int soLuong) {
		loginAdmin()
		WebUI.navigateToUrl("${GlobalVariable.baseUrl}/Admin/SanPhamSua/${id}")
		WebUI.waitForPageLoad(10)
		TestObject ton = new TestObject('ton').addProperty('id', ConditionType.EQUALS, 'SoLuongTon')
		TestObject btn = new TestObject('btn').addProperty('xpath', ConditionType.EQUALS, "//button[@type='submit']")
		WebUI.setText(ton, soLuong.toString())
		WebUI.click(btn)
		WebUI.waitForPageLoad(10)
		WebUI.navigateToUrl("${GlobalVariable.baseUrl}/Account/Logout")
		WebUI.waitForPageLoad(10)
	}
```
```groovy
	@Keyword
	def setNumberField(String id, String value) {
		WebUI.executeJavaScript("""
			var el = document.getElementById(arguments[0]);
			if (el) {
				el.value = arguments[1];
				el.dispatchEvent(new Event('input', { bubbles: true }));
				el.dispatchEvent(new Event('change', { bubbles: true }));
			}
		""", Arrays.asList(id, value))
	}
```
- **Giải thích `setNumberField` & `resetStock`:**
  - `setNumberField` dùng để gán giá trị cho các ô số có định dạng/JS binding như `GiaBanText` và `SoLuongTon` trong `Admin/SanPhamTao` (`TC_AD_SP_01:26-27`), tránh lỗi `WebUI.setText` không kích hoạt sự kiện JS hoặc gặp trạng thái phần tử không tương tác trực tiếp được.
  - `resetStock` **không dùng JDBC**, mà thao tác qua giao diện web Admin (`/Admin/SanPhamSua/{id}`) để cập nhật cột `SanPham.SoLuongTon`, sau đó gọi `/Account/Logout`. Các TC gọi `resetStock`: `TC_AD_DH_03`, `TC_GH_07`, `TC_GH_07B`, `TC_GH_12`, `TC_GH_13`, `TC_DH_26`, `TC_TON_01`, `TC_TON_02`.

### B3. Thiết kế dữ liệu test
- **Data File:** `Data Files/BoundaryData.csv` (và `BoundaryData.dat`) gồm 3 cột (`field, length, expectedMsg`), **8 dòng dữ liệu** kiểm thử biên độ dài (`DiaChiGiao` 255/256, `GhiChu` 500/501, `TenKhachHang` 100/101, `SoDienThoai` 15/16), được dùng bởi **`TC_DH_11`**.
- **Tài khoản demo (ẩn mật khẩu):**
  - Quản trị viên (`QuanTri`): `admin@doanvat.vn`
  - Khách hàng (`KhachHang`): `khachtest@doanvat.vn`, `an@gmail.com`
- **Sản phẩm dùng trong test (truy vấn `dbo.SanPham`):**

| `MaSanPham` | Tên sản phẩm | Giá bán | Giảm giá | Tồn hiện tại | Mục đích phân bổ trong test |
|---:|---|---:|---:|---:|---|
| `24` | Bánh Bông Lan Hura 25g | 35.000đ | 0% | 17 | SP chính cho các luồng Đặt hàng, VNPay, MoMo, Mua ngay |
| `25` | snack oshi cà chua | 5.000đ | 0% | 30 | Test sản phẩm phụ / giỏ hàng |
| `26` | Bánh danisa 908g | 300.000đ | 10% | 28 | Test tính giá sau giảm (`TC_GH_02`: 270.000đ), cập nhật SL |
| `27` | Bánh cosy | 40.000đ | 0% | 2 | Test Giỏ hàng, biên tồn kho (`resetStock(27, 4)` ở `TC_GH_07`, `TC_GH_12`, `TC_GH_13`, `TC_TON_01`, `TC_TON_02`) |

- **Chuẩn bị/khôi phục dữ liệu & phụ thuộc thứ tự:** Các TC `TC_AD_DH_03`, `TC_GH_07`, `TC_GH_07B`, `TC_GH_12`, `TC_GH_13`, `TC_DH_26`, `TC_TON_01`, `TC_TON_02` chủ động gọi `resetStock(...)` ở đầu kịch bản để tránh xung đột tồn kho; `TC_AD_SP_01` sinh tên SP động theo `System.currentTimeMillis()`.

### B4. Thiết kế chi tiết test case
- **Quy ước đặt mã TC:**
  - `TC_DN_*`: Đăng nhập / Đăng xuất; `TC_KH_DK_*`: Đăng ký; `TC_KH_TK_*`: Tài khoản / Quên mật khẩu.
  - `TC_TK_*`: Tìm kiếm; `TC_KH_SP_*`: Sản phẩm phía khách; `TC_KH_LH_*`: Liên hệ; `TC_KH_TT_*`: Tin tức; `TC_KH_UI_*`: Giao diện Responsive.
  - `TC_GH_*`: Giỏ hàng; `TC_DH_*`: Đặt hàng; `TC_MM_*`: MoMo; `TC_VNP_*`: VNPay; `TC_TON_*`: Tồn kho; `TC_BM_*`: Bảo mật.
  - `TC_AD_PQ_*`, `TC_AD_SP_*`, `TC_AD_DM_*`, `TC_AD_DH_*`, `TC_AD_ND_*`, `TC_AD_LH_*`, `TC_AD_PN_*`, `TC_AD_TK_*`: Phân hệ Admin.
- **Cấu trúc cột Excel (`TestCase_Admin`, `TestCase_KhachHang`):**
  `ID | Module | Tên test case | Kỹ thuật thiết kế | Mức ưu tiên | Điều kiện tiên quyết | Các bước thực hiện | Dữ liệu test | Kết quả mong đợi | Kết quả thực tế | Trạng thái | Tham chiếu code (file:dòng) | Tự động hóa Katalon | Ghi chú | Người thực hiện`
  - *Mẫu 1:* `TC_DN_02 | Admin - Phân quyền | Đăng nhập tài khoản Admin thành công | Phân vùng tương đương | Rất cao | Có tài khoản QuanTri hoạt động | 1. Mở /Account/Login 2. Nhập email admin, [ĐÃ ẨN] 3. Bấm Đăng nhập | admin@doanvat.vn / [ĐÃ ẨN] | Chuyển hướng sang /Admin | - | Chưa chạy | AccountController.cs:49-50 | Tự động | - | Hà Anh`
  - *Mẫu 2:* `TC_GH_01 | Khách hàng - Giỏ hàng | Thêm sản phẩm vào giỏ từ trang chi tiết | Phân vùng tương đương | Rất cao | SP id=27 còn hàng | 1. Mở /SanPham/ChiTiet/27 2. Thêm vào giỏ | id=27, sl=1 | Thêm thành công, giỏ có Bánh cosy 40.000 | - | Chưa chạy | GioHangController.cs:18-70 | Tự động | - | Hồng Hà`
- **Minh họa 5 kỹ thuật thiết kế test case (từ 135 TC):**

| Kỹ thuật | ID TC | Mô tả ngắn | Dữ liệu đầu vào | Kết quả mong đợi |
|---|---|---|---|---|
| Phân vùng tương đương | `TC_DN_01` | Đăng nhập tài khoản khách hợp lệ | `khachtest@doanvat.vn`, `[ĐÃ ẨN]` | Chuyển về trang chủ `/` |
| Giá trị biên | `TC_DH_11` | Biên độ dài 4 trường form Đặt hàng (`BoundaryData`) | `DiaChiGiao` 255/256, `GhiChu` 500/501, `TenKhachHang` 100/101, `SoDienThoai` 15/16 | Đúng biên thì `HoanTat`, vượt 1 ký tự hiện thông báo lỗi |
| Bảng quyết định | `TC_DH_04`, `TC_DH_05` | Phí vận chuyển theo khu vực tỉnh/thành | `Hà Nội` vs `TP. Hồ Chí Minh` | Miền Bắc = `15.000 đ`; ngoài miền Bắc = `20.000 đ` |
| Chuyển trạng thái | `TC_AD_DH_05`, `TC_AD_DH_06` | Chuyển ngược `DaGiao → ChoDuyet` hoặc `DaHuy → DaGiao` | `trangThai = ChoDuyet / DaGiao` | Kỳ vọng bị chặn chuyển trạng thái không hợp lệ |
| Đoán lỗi | `TC_BM_01`, `TC_BM_02` | IDOR xem đơn người khác theo `id`; SQLi trên ô tìm kiếm | `id=1`; `q=' OR 1=1 --` | Từ chối truy cập đơn người khác; không lỗi SQL |

- **3 kịch bản nhiều bước để vẽ Sequence Diagram:**
  1. **Đặt hàng tiền mặt (`TC_DH_01`):** `openBrowser` → `navigateToUrl(/SanPham/ChiTiet/24)` → `click(button_btnThemGio)` → `navigateToUrl(/GioHang)` → `click(a_t hng  Thanh ton)` → `verifyMatch(.*/DonHang/DatHang.*)` → `setText` (TenKhachHang, SoDienThoai, DiaChiGiao, GhiChu) + `selectOptionByValue(TinhThanh)` → `verifyElementAttributeValue(PhiVanChuyen=15000)` → `click(button_Xc nhn t hng)` → `verifyMatch(.*/DonHang/HoanTat.*)` + `verifyTextPresent('Đặt hàng thành công')`.
  2. **Thanh toán MoMo (`TC_DH_08`):** `navigateToUrl(/GioHang/Them?id=24&sl=1)` → `navigateToUrl(/GioHang)` → `click(a_t hng  Thanh ton)` → điền form + `selectOptionByValue(HinhThucThanhToan='MoMo')` → `click(button_Xc nhn t hng)` → `waitForElementPresent(Page_Cng thanh ton MoMo/a_backButton)` → `click(a_HU GIAO DCH)` → `waitForElementPresent(a_Tip tc mua sm)` → `verifyTextNotPresent('Thanh toán MoMo thành công!')`.
  3. **Phân quyền Admin (`TC_AD_PQ_01`):** `WebHelpers.openAndGo('/Admin/DonHang')` → `verifyMatch(getUrl(), '.*/Account/Login.*')` → `navigateToUrl('/BaoCao')` → `waitForPageLoad(10)` → `verifyMatch(getUrl(), '.*/Account/Login.*')` → `closeBrowser()`.

### B5. Mẫu script
- **Mẫu script hoàn chỉnh (`TC_AD_PQ_01`, 14 dòng):**
```groovy
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/Admin/DonHang')
WebUI.verifyMatch(WebUI.getUrl(), '.*/Account/Login.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/BaoCao')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/Account/Login.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
```
- **Mẫu Data Binding (`TC_DH_11`, dòng 13-32):**
```groovy
def data = findTestData('BoundaryData')
for (int row = 1; row <= data.getRowNumbers(); row++) {
    String field = data.getValue('field', row)
    int len = Integer.parseInt(data.getValue('length', row))
    String exp = data.getValue('expectedMsg', row)
    CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/GioHang/Them?id=24&sl=1')
    WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang')
    WebUI.waitForPageLoad(10)
    WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
    WebUI.waitForPageLoad(10)
    String val = 'a' * len
    CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('Nguyen A', '0348320822', 'Ha Noi', 'Hà Nội', 'TienMat', '')
    WebUI.executeJavaScript("var el=document.getElementsByName(arguments[0])[0]; el.removeAttribute('maxlength'); el.value=arguments[1]; if(el.form) el.form.noValidate=true;", Arrays.asList(field, val))
    WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
    WebUI.waitForPageLoad(10)
    if (exp == 'OK') { WebUI.verifyMatch(WebUI.getUrl(), '.*/DonHang/HoanTat.*', true, FailureHandling.STOP_ON_FAILURE) }
    else { WebUI.verifyTextPresent(exp, false, FailureHandling.STOP_ON_FAILURE) }
    WebUI.closeBrowser()
}
```
- **Cách xác nhận kết quả & xử lý bán tự động:** Chủ yếu dùng `WebUI.verifyMatch` (URL/regex), `WebUI.verifyTextPresent` / `verifyTextNotPresent`, `WebUI.verifyElementPresent`, `WebUI.verifyElementAttributeValue` với `FailureHandling.STOP_ON_FAILURE` (không query DB trực tiếp). Các TC bán tự động (`TC_MM_04`, `TC_VNP_03`) mở tới cổng thanh toán rồi dừng để người kiểm thử thao tác tay (hoặc tách sang các case tự động nhập thẻ NCB `TC_VNP_05..09`).

### B6. Tài nguyên ảnh minh chứng (`D:\test_case\KiemThu_DoAnVat\Reports`)
- Đã có **2 lần chạy** từ ngày `2026-12-02` (không chạy lại):
  - `Reports/20261202_235144/TS_Smoke/20261202_235144/` — có báo cáo HTML (`TS_Smoke.html`, `20261202_235144.html`), `JUnit_Report.xml`, `20261202_235144.csv`.
  - `Reports/20261202_235451/TS_Regression/20261202_235451/` — có ảnh PNG chụp lúc chạy (`1796230671814.png`, ...) và thư mục con `Reports/Screenshots/` do `TL_Screenshot` tạo.
  - Ngoài ra có ảnh `D:/test_case/tc08_momo_thanh_cong.png` được cấu hình chụp trong `TC_DH_08`.

### B7. Nhóm và Git (xác nhận 3 nhánh web)
Nguồn: `git log origin/<nhánh> --stat --oneline` tại `D:\test_case\KiemThu_DoAnVat`:

| Nhánh | Tác giả | Số commit | File chính / Ghi chú |
|---|---|---:|---|
| `origin/Huy_Hoang_Backend` | `Yume - Dev` | 2 | **Chỉ có `README.md`** (`ad62432`, `272a07c`). Code backend nằm chung trong commit `d452aa5` (`A3 code demo`) trên `origin/main` (**CẦN XÁC NHẬN**). |
| `origin/Manh_FontEnd` | `LeManhnek`, `Yume - Dev` | 3 | Commit `0098920` (`Add files via upload` — 100 file): `Content/`, `Scripts/`, `Views/`, `HinhAnh/`, `favicon.ico`. |
| `origin/Dung_Database` | `Nguyễn Thùy Dung`, `Yume - Dev` | 3 | Commit `ce7a7ad` (`Add SQL database for DoAnVatA3`): `DoAnVatA3_Full.sql` (501 dòng). |
