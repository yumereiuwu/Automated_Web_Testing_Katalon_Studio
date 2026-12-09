# MÔ TẢ TOÀN BỘ BỘ TEST AUTOMATION (KiemThu_DoAnVat)

## (a) Tổng quan kiến trúc và cách chạy bộ test

1. **Luồng chạy Test Suite:** Dự án Katalon 11.7.0 (`KiemThu_DoAnVat.prj`) kiểm thử website ASP.NET MVC 5 tại `http://localhost:61445` (`Profiles/default.glbl`). Thông thường chạy `TS_Smoke` (10 TC cốt lõi) để kiểm tra nhanh hệ thống sống, sau đó chạy `TS_Regression` (144 TC tự động/bán tự động) để hồi quy toàn bộ.
2. **Vai trò `WebHelpers.groovy`:** Lớp Custom Keyword (`Keywords/vn/doanvat/WebHelpers.groovy`) gom các thao tác lặp lại như mở trình duyệt, đăng nhập, thêm giỏ hàng, điền form đặt hàng, nạp tồn kho, thanh toán VNPay.
3. **Vai trò `Object Repository/`:** Lưu trữ các Test Object (XPath/ID/CSS) ánh xạ tới nút bấm, ô nhập liệu trên giao diện web và cổng MoMo, giúp nhiều TC dùng chung mà không viết lại selector.
4. **Vai trò `TL_Screenshot.groovy`:** Test Listener (`Test Listeners/TL_Screenshot.groovy`) tự động chạy sau mỗi TC (`@AfterTestCase`): nếu TC bị `FAILED` hoặc `ERROR` thì chụp màn hình lưu vào `Reports/Screenshots/<ten_tc>.png` rồi đóng trình duyệt.
5. **Data Binding:** Có tệp `Data Files/BoundaryData.csv` (và `BoundaryData.dat`) chứa 8 dòng biên độ dài (`DiaChiGiao`, `GhiChu`, `TenKhachHang`, `SoDienThoai`). Chỉ **1 TC duy nhất** gọi dữ liệu này bằng code `findTestData('BoundaryData')` là `TC_DH_11` (`Scripts/Đặt hàng/TC_DH_11/ScriptTC_DH_11.groovy:13`); không gắn Data Binding ở cấp Test Suite (`TS_Regression.ts`).
6. **`resetStock`:** Keyword `WebHelpers.resetStock(id, soLuong)` đăng nhập Admin, vào `/Admin/SanPhamSua/{id}` để đặt lại `SoLuongTon` trước khi test vượt tồn, rồi đăng xuất (được 8 TC gọi).

## (b) Chi tiết từng Keyword trong `WebHelpers.groovy`

| STT | Tên Keyword | Tham số | Chức năng chính | Số TC gọi |
|---|---|---|---|---|
| 1 | `openAndGo` | `String path` | Mở Chrome, phóng to cửa sổ, điều hướng tới `baseUrl + path` và chờ trang tải (10s). | 112 |
| 2 | `login` | `String email, String pass` | Vào `/Account/Login`, nhập email và mật khẩu (`[ĐÃ ẨN]`), bấm Đăng nhập và chờ trang tải. | 4 |
| 3 | `loginAdmin` | *(không có)* | Gọi `login(...)` bằng tài khoản quản trị mặc định (`[ĐÃ ẨN]`). | 34 |
| 4 | `addToCart` | `int id, int sl = 1` | Gọi `/GioHang/Them?id=...&sl=...`, vào `/GioHang` và kiểm tra URL chứa `/GioHang`. | 8 |
| 5 | `fillShipping` | `ten, sdt, diaChi, tinhThanh, hinhThuc='TienMat', ghiChu=''` | Điền form giao hàng trên trang `/DonHang/DatHang` (tên, SĐT, địa chỉ, tỉnh, phương thức, ghi chú). | 12 |
| 6 | `changeOrderStatus` | `int orderId, String status` | Vào `/Admin/DonHangXem/{orderId}`, chọn trạng thái đơn và bấm Cập nhật. | 0 |
| 7 | `createOrderCash` | `int spId=24, int sl=1, String tinh='Hà Nội'` | Thêm SP vào giỏ, sang Đặt hàng, điền thông tin `TienMat` và bấm Xác nhận đặt hàng. | 4 |
| 8 | `createOrderMomo` | `int spId=24, int sl=1` | Thêm SP vào giỏ, sang Đặt hàng, chọn `MoMo` và bấm Xác nhận đặt hàng. | 2 |
| 9 | `resetStock` | `int id, int soLuong` | Đăng nhập Admin, vào `/Admin/SanPhamSua/{id}` cập nhật `SoLuongTon`, sau đó đăng xuất. | 8 |
| 10 | `setNumberField` | `String id, String value` | Dùng JavaScript gán `value` cho input số theo `id` và kích hoạt sự kiện `input`, `change`. | 3 |
| 11 | `payWithVnpayNcb` | `cardNo, holder, issueDate, otp=null` | Trên VNPay Sandbox: chọn Thẻ nội địa -> NCB -> nhập số thẻ, tên, ngày phát hành -> Tiếp tục -> nhập OTP (nếu có). | 5 |

## (c) Danh sách chi tiết 147 Test Case (nhóm theo Module)

### Module: Admin - Phân quyền (6 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_DN_02` | Đăng nhập tài khoản Admin thành công | 1. Mở /Account/Login 2. Nhập email admin, mật khẩu đúng 3. Bấm Đăng nhập | Kiểm tra URL/chuỗi khớp `.*localhost:\\d+/Admin.*` | ĐK: Có tài khoản QuanTri hoạt động; DL: admin@doanvat.vn | Tự động | Phân vùng tương đương |
| `TC_DN_04` | Đăng nhập Admin sai mật khẩu | 1. Nhập email admin và mật khẩu sai 2. Bấm Đăng nhập | Kiểm tra trang có chữ `Email hoặc mật khẩu không đúng.` | ĐK: Ở /Account/Login; DL: admin@doanvat.vn / saimatkhau | Tự động | Phân vùng tương đương |
| `TC_DN_08` | Khách hàng thường truy cập trái phép /Admin | 1. Đăng nhập user thường 2. Truy cập /Admin | Kiểm tra URL/chuỗi khớp `.*localhost:\\d+/Account/Login.*` | ĐK: Đã đăng nhập KhachHang; DL: khachtest@doanvat.vn | Tự động | Đoán lỗi |
| `TC_AD_PQ_01` | Chưa đăng nhập truy cập /Admin/DonHang và /BaoCao | 1. Mở /Admin/DonHang 2. Mở /BaoCao | Kiểm tra URL/chuỗi khớp `.*/Account/Login.*`; Kiểm tra URL/chuỗi khớp `.*/Account/Login.*` | ĐK: Chưa đăng nhập; DL: - | Tự động | Đoán lỗi |
| `TC_AD_PQ_02` | User thường POST thẳng /Admin/DonHangTrangThai | 1. Gửi POST /Admin/DonHangTrangThai | Kiểm tra URL/chuỗi khớp `.*/Account/Login.*` | ĐK: Đã đăng nhập KhachHang; DL: id=1, trangThai=DaGiao | Tự động | Đoán lỗi |
| `TC_AD_PQ_03` | Admin đăng xuất rồi bấm Back trình duyệt | 1. Vào /Admin 2. Bấm /Account/Logout 3. Quay lại /Admin | Kiểm tra URL/chuỗi khớp `.*/Account/Login.*` | ĐK: Đã đăng nhập Admin; DL: - | Tự động | Đoán lỗi |

### Module: Admin - Sản phẩm (13 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_AD_SP_01` | Thêm sản phẩm mới hợp lệ kèm upload ảnh .jpg | 1. Vào /Admin/SanPhamTao 2. Nhập đủ thông tin, upload test.jpg 3. Bấm Lưu | Kiểm tra trang có chữ `Đã thêm sản phẩm.` | ĐK: Đã đăng nhập Admin; DL: TenSanPham="SP Test Auto", GiaBan=25000, SoLuongTon=50 | Tự động | Phân vùng tương đương |
| `TC_AD_SP_02` | Thêm sản phẩm bỏ trống Tên sản phẩm | 1. Vào /Admin/SanPhamTao 2. Để trống TenSanPham 3. Lưu | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: TenSanPham="" | Tự động | Phân vùng tương đương |
| `TC_AD_SP_03` | Thêm sản phẩm với SoLuongTon âm (-1) | 1. Nhập SoLuongTon=-1 2. Bấm Lưu | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: SoLuongTon=-1 | Tự động | Phân tích giá trị biên |
| `TC_AD_SP_04` | Upload ảnh sai định dạng (.txt) khi tạo sản phẩm | 1. Chọn file test.txt 2. Bấm Lưu | Kiểm tra trang có chữ `Chỉ cho phép ảnh .jpg, .jpeg, .png, .gif, .webp` | ĐK: Đã đăng nhập Admin; DL: AnhUpload=test.txt | Tự động | Đoán lỗi |
| `TC_AD_SP_05` | Sửa giá bán, % giảm giá và tồn kho sản phẩm | 1. Vào /Admin/SanPhamSua/{id} 2. Sửa GiaBan, PhanTramGiam, SoLuongTon 3. Lưu | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: GiaBan=30000, PhanTramGiam=10, SoLuongTon=20 | Tự động | Phân vùng tương đương |
| `TC_AD_SP_06` | Ngừng hoạt động sản phẩm (ẩn khỏi storefront) | 1. Bấm Ngừng bán SP 2. Kiểm tra /SanPham | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: - | Tự động | Chuyển trạng thái |
| `TC_AD_SP_07` | Xóa hẳn sản phẩm khỏi hệ thống | 1. Bấm Xóa SP | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin, có SP test; DL: - | Tự động | Phân vùng tương đương |
| `TC_AD_SP_08` | Thêm sản phẩm với Giá bán âm (-1000) | 1. Nhập GiaBan=-1000 2. Bấm Lưu | Kiểm tra URL/chuỗi khớp `-1000`; Kiểm tra trang không có chữ `Server Error`; Kiểm tra trang không có chữ `Đã thêm sản phẩm.` | ĐK: Đã đăng nhập Admin; DL: GiaBan=-1000 | Tự động | Phân tích giá trị biên |
| `TC_AD_SP_09` | Biên PhanTramGiam: 0, 100, 101, -1 | 1. Nhập PhanTramGiam lần lượt 0, 100, 101, -1 | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: 0, 100, 101, -1 | Tự động | Phân tích giá trị biên |
| `TC_AD_SP_10` | Biên TenSanPham 150 / 151 ký tự | 1. Nhập TenSanPham 150 và 151 ký tự | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: 150 / 151 ký tự | Tự động | Phân tích giá trị biên |
| `TC_AD_SP_11` | Sản phẩm SoLuongTon=0 hiển thị 'Tạm hết hàng' ở trang khách | 1. Mở /SanPham/ChiTiet/{id} của SP tồn=0 | Kiểm tra trang không có chữ `Server Error` | ĐK: SP có SoLuongTon=0; DL: SoLuongTon=0 | Tự động | Chuyển trạng thái |
| `TC_AD_SP_12` | Tên sản phẩm chứa <script>alert(1)</script> (XSS) | 1. Tạo SP tên chứa <script>alert(1)</script> 2. Xem ở /SanPham | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: <script>alert(1)</script> | Tự động | Đoán lỗi |
| `TC_AD_SP_13` | Ngừng bán SP đang nằm trong giỏ khách rồi khách bấm Cập nhật | 1. Khách thêm SP 2. Admin bấm Ngừng bán 3. Khách bấm Cập nhật ở /GioHang | Kiểm tra trang không có chữ `Server Error` | ĐK: SP đang trong giỏ khách; DL: - | Tự động | Đoán lỗi |

### Module: Admin - Danh mục (3 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_AD_DM_01` | Thêm và sửa danh mục mới hợp lệ | 1. Tạo danh mục mới 2. Sửa tên danh mục | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: TenDanhMuc="DM Test" | Tự động | Phân vùng tương đương |
| `TC_AD_DM_02` | Xóa danh mục đang có sản phẩm | 1. Bấm Xóa danh mục đang chứa SP | Kiểm tra trang không có chữ `Server Error` | ĐK: Danh mục còn SP; DL: MaDanhMuc=1 | Tự động | Đoán lỗi |
| `TC_AD_DM_03` | Thêm danh mục bỏ trống tên | 1. Vào /Admin/DanhMucTao 2. Để trống TenDanhMuc 3. Lưu | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: TenDanhMuc="" | Tự động | Phân vùng tương đương |

### Module: Admin - Đơn hàng (10 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_AD_DH_01` | Xem danh sách và chi tiết đơn hàng | 1. Vào /Admin/DonHang 2. Bấm Xem chi tiết | Kiểm tra trang không có chữ `Server Error` | ĐK: Có đơn hàng; DL: page=1 | Tự động | Phân vùng tương đương |
| `TC_AD_DH_02` | Chuyển trạng thái: ChoDuyet -> DaXacNhan -> DangGiao -> DaGiao | 1. Đổi lần lượt sang DaXacNhan, DangGiao, DaGiao | Kiểm tra trang có chữ `Đã xác nhận` | ĐK: Có đơn ChoDuyet; DL: DaXacNhan, DangGiao, DaGiao | Tự động | Chuyển trạng thái |
| `TC_AD_DH_03` | Chuyển trạng thái sang DaHuy và kiểm tra hoàn kho | 1. Ghi nhận tồn kho 2. Đổi đơn sang DaHuy 3. Kiểm tra lại tồn kho | Kiểm tra trang có chữ `Đã hủy` | ĐK: Có đơn ChoDuyet (Cần resetStock(27,4) trước khi chạy); DL: trangThai=DaHuy | Tự động | Chuyển trạng thái |
| `TC_AD_DH_04` | Gửi trạng thái đơn hàng không hợp lệ qua POST | 1. POST /Admin/DonHangTrangThai với trangThai="KhongHopLe" | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: trangThai="KhongHopLe" | Tự động | Đoán lỗi |
| `TC_AD_DH_05` | Đơn DaGiao chuyển ngược lại ChoDuyet | 1. Vào DonHangXem của đơn DaGiao 2. Chọn ChoDuyet và cập nhật | Kiểm tra trang có chữ `Đơn hàng` | ĐK: Có đơn DaGiao; DL: ChoDuyet | Tự động | Chuyển trạng thái |
| `TC_AD_DH_06` | Đơn DaHuy chuyển sang DaGiao | 1. Đổi đơn DaHuy sang DaGiao | Kiểm tra trang không có chữ `Server Error` | ĐK: Có đơn DaHuy; DL: DaGiao | Tự động | Chuyển trạng thái |
| `TC_AD_DH_07` | Xem đơn hàng không tồn tại id=99999 | 1. Mở /Admin/DonHangXem/99999 | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: id=99999 | Tự động | Đoán lỗi |
| `TC_AD_DH_08` | Đơn MoMo/VNPay ChuaThanhToan chuyển sang DaGiao | 1. Đổi đơn sang DaGiao | Kiểm tra trang không có chữ `Server Error` | ĐK: Có đơn ChuaThanhToan; DL: DaGiao | Tự động | Bảng quyết định |
| `TC_AD_DH_09` | Phân trang danh sách đơn hàng (page=1, 2, 999) | 1. Mở /Admin/DonHang?page=1, page=2, page=999 | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: page=1,2,999 | Tự động | Phân tích giá trị biên |
| `TC_AD_DH_10` | Đơn tiền mặt mới đặt từ khách xuất hiện ở Admin với ChoDuyet | 1. Khách đặt đơn 2. Admin vào /Admin/DonHang | Kiểm tra trang không có chữ `Server Error` | ĐK: Khách vừa đặt đơn tiền mặt; DL: - | Tự động | Phân vùng tương đương |

### Module: Admin - Người dùng (4 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_AD_ND_01` | Khóa và mở khóa tài khoản khách hàng | 1. Bấm Khóa 2. Bấm Mở khóa | Kiểm tra trang có chữ `khachtest@doanvat.vn` | ĐK: Có tài khoản KhachHang; DL: khachtest@doanvat.vn | Tự động | Chuyển trạng thái |
| `TC_AD_ND_02` | Không cho phép xóa tài khoản Quản trị | 1. POST /Admin/QuanLyTaiKhoanXoa với id Admin | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: id=1 | Tự động | Đoán lỗi |
| `TC_AD_ND_03` | Khách bị khóa đăng nhập báo lỗi | 1. Admin khóa user 2. User đăng nhập | Kiểm tra trang không có chữ `Server Error` | ĐK: Tài khoản đang bị khóa; DL: khachtest@doanvat.vn | Tự động | Chuyển trạng thái |
| `TC_AD_ND_04` | Admin tự xóa chính mình | 1. POST /Admin/QuanLyTaiKhoanXoa với id chính mình | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: id=1 | Tự động | Đoán lỗi |

### Module: Admin - Thống kê (1 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_AD_TK_01` | Xem trang Báo cáo thống kê và Xuất Excel | 1. Vào /BaoCao 2. Tải /BaoCao/XuatExcel | Hiển thị số liệu và tải được file .xls | ĐK: Đã đăng nhập Admin; DL: - | Thủ công | Phân vùng tương đương |

### Module: Admin - Liên hệ (2 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_AD_LH_01` | Admin xem liên hệ tự đánh dấu DaDoc=true | 1. Vào /Admin/QuanLyLienHeXem/{id} | Kiểm tra trang không có chữ `Server Error` | ĐK: Có liên hệ chưa đọc; DL: - | Tự động | Chuyển trạng thái |
| `TC_AD_LH_02` | Admin xóa tin nhắn liên hệ | 1. Bấm Xóa liên hệ | Kiểm tra trang không có chữ `Server Error` | ĐK: Có liên hệ; DL: - | Tự động | Phân vùng tương đương |

### Module: Admin - Phiếu nhập (3 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_AD_PN_01` | Tạo phiếu nhập hợp lệ cộng tồn kho | 1. Vào /Admin/PhieuNhapTao 2. Nhập mã phiếu mới, SL=5 3. Lưu | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập Admin; DL: MaPhieu=PN_TEST, SoLuong=5 | Tự động | Phân vùng tương đương |
| `TC_AD_PN_02` | Tạo phiếu nhập trùng mã phiếu | 1. Nhập MaPhieu đã có 2. Lưu | Kiểm tra trang không có chữ `Server Error` | ĐK: Mã phiếu đã tồn tại; DL: MaPhieu trùng | Tự động | Đoán lỗi |
| `TC_AD_PN_03` | Xóa phiếu nhập khi tồn kho thấp hơn số lượng nhập | 1. Bấm Xóa phiếu nhập | Kiểm tra trang không có chữ `Server Error` | ĐK: SP có tồn < số lượng phiếu nhập; DL: - | Tự động | Đoán lỗi |

### Module: Khách hàng - Tài khoản (17 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_DN_01` | Đăng nhập tài khoản khách hàng thành công | 1. Mở /Account/Login 2. Nhập khachtest@doanvat.vn 3. Đăng nhập | Kiểm tra URL/chuỗi khớp `.*localhost:\\d+/?$` | ĐK: Có tài khoản KhachHang; DL: khachtest@doanvat.vn / [ĐÃ ẨN] | Tự động | Phân vùng tương đương |
| `TC_DN_03` | Đăng nhập khách hàng sai mật khẩu | 1. Nhập sai MK 2. Đăng nhập | Kiểm tra trang có chữ `Email hoặc mật khẩu không đúng.` | ĐK: Ở /Account/Login; DL: saimatkhau | Tự động | Phân vùng tương đương |
| `TC_DN_05` | Đăng nhập bỏ trống Email | 1. Bỏ trống Email 2. Đăng nhập | Kiểm tra trang có chữ `Vui lòng nhập email` | ĐK: Ở /Account/Login; DL: Email="" | Tự động | Phân vùng tương đương |
| `TC_DN_06` | Đăng nhập bỏ trống Mật khẩu | 1. Bỏ trống Mật khẩu 2. Đăng nhập | Kiểm tra trang có chữ `Vui lòng nhập mật khẩu` | ĐK: Ở /Account/Login; DL: MatKhau="" | Tự động | Phân vùng tương đương |
| `TC_DN_07` | Đăng nhập bằng Email chưa đăng ký | 1. Nhập email chưa ĐK 2. Đăng nhập | Kiểm tra trang có chữ `Email hoặc mật khẩu không đúng.` | ĐK: Ở /Account/Login; DL: khongco@doanvat.vn | Tự động | Phân vùng tương đương |
| `TC_KH_DK_01` | Đăng ký tài khoản mới hợp lệ | 1. Mở /Account/Register 2. Nhập đủ thông tin 3. Đăng ký | Kiểm tra trang có chữ `Đăng ký` | ĐK: Chưa đăng nhập; DL: Email ngẫu nhiên | Tự động | Phân vùng tương đương |
| `TC_KH_DK_02` | Đăng ký với Email đã tồn tại | 1. Nhập khachtest@doanvat.vn 2. Đăng ký | Kiểm tra trang có chữ `Đăng ký` | ĐK: Email đã có; DL: khachtest@doanvat.vn | Tự động | Đoán lỗi |
| `TC_KH_DK_03` | Đăng ký mật khẩu 3 ký tự và xác nhận không khớp | 1. Nhập MK 3 ký tự, xác nhận khác 2. Đăng ký | Kiểm tra trang có chữ `Đăng ký` | ĐK: Ở /Account/Register; DL: MatKhau=123 | Tự động | Phân tích giá trị biên |
| `TC_KH_DK_04` | Đăng ký bỏ trống Họ tên | 1. Bỏ trống HoTen 2. Đăng ký | Kiểm tra trang có chữ `Đăng ký` | ĐK: Ở /Account/Register; DL: HoTen="" | Tự động | Phân vùng tương đương |
| `TC_KH_DK_05` | Đăng ký Email sai định dạng | 1. Nhập Email="abc" 2. Đăng ký | Kiểm tra trang có chữ `Đăng ký` | ĐK: Ở /Account/Register; DL: Email="abc" | Tự động | Phân vùng tương đương |
| `TC_KH_DK_06` | Biên độ dài mật khẩu đăng ký: 3, 4, 100, 101 ký tự | 1. Test lần lượt độ dài 3, 4, 100, 101 | Kiểm tra trang có chữ `Đăng ký` | ĐK: Ở /Account/Register; DL: 3, 4, 100, 101 | Tự động | Phân tích giá trị biên |
| `TC_KH_DK_07` | Đăng ký Email khác hoa/thường với email đã có | 1. Đăng ký với KHACHTEST@DOANVAT.VN | Kiểm tra trang có chữ `Đăng ký` | ĐK: khachtest@doanvat.vn đã tồn tại; DL: KHACHTEST@DOANVAT.VN | Tự động | Đoán lỗi |
| `TC_KH_TK_01` | Đăng xuất khỏi hệ thống | 1. Truy cập /Account/Logout | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập; DL: - | Tự động | Phân vùng tương đương |
| `TC_KH_TK_02` | Quên mật khẩu với email không tồn tại | 1. Nhập email không tồn tại 2. Gửi OTP | Kiểm tra trang không có chữ `Server Error` | ĐK: Ở /Account/ForgotPassword; DL: khongtontai@test.vn | Tự động | Phân vùng tương đương |
| `TC_KH_TK_03` | Quên mật khẩu: nhập OTP sai | 1. Nhập OTP sai 2. Xác nhận | Hiện "Mã OTP không đúng." | ĐK: Đã gửi OTP tới email hợp lệ; DL: Otp=000000 | Thủ công | Đoán lỗi |
| `TC_KH_TK_04` | SQL Injection ở ô Email đăng nhập | 1. Nhập "' OR 1=1 --" vào Email 2. Đăng nhập | Kiểm tra trang không có chữ `Server Error` | ĐK: Ở /Account/Login; DL: ' OR 1=1 -- | Tự động | Đoán lỗi |
| `TC_DN_09` | Đăng xuất tài khoản khách hàng | 1. Đăng nhập an@gmail.com 2. Truy cập /Account/Logout | Kiểm tra trang có chữ `ĐĂNG NHẬP` | ĐK: Đã đăng nhập tài khoản khách; DL: an@gmail.com | Tự động | Phân vùng tương đương |

### Module: Khách hàng - Tìm kiếm (7 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_TK_01` | Tìm kiếm theo từ khóa tên sản phẩm | 1. Nhập 'Hura', nhấn Enter | Kiểm tra URL/chuỗi khớp `.*q=Hura.*`; Kiểm tra trang có chữ `Bánh Bông Lan Hura 25g`; Kiểm tra trang có chữ `Hiển thị 1–1 của 1 kết quả` | ĐK: Ở /SanPham; DL: q=Hura | Tự động | Phân vùng tương đương |
| `TC_TK_02` | Tìm kiếm theo từ khóa danh mục | 1. Nhập 'Snack', nhấn Enter | Kiểm tra URL/chuỗi khớp `.*q=Snack.*`; Kiểm tra trang có chữ `Hiển thị 1–9 của 9 kết quả`; Kiểm tra trang có chữ `snack khoai tây` | ĐK: Ở /SanPham; DL: q=Snack | Tự động | Phân vùng tương đương |
| `TC_TK_03` | Tìm kiếm không phân biệt chữ hoa/thường | 1. Nhập 'HURA', nhấn Enter | Kiểm tra URL/chuỗi khớp `.*q=HURA.*`; Kiểm tra trang có chữ `Hiển thị 1–1 của 1 kết quả`; Kiểm tra trang có chữ `Bánh Bông Lan Hura 25g` | ĐK: Ở /SanPham; DL: q=HURA | Tự động | Phân vùng tương đương |
| `TC_TK_04` | Tìm kiếm từ khóa không tồn tại | 1. Nhập 'xyzabc123', nhấn Enter | Kiểm tra URL/chuỗi khớp `.*q=xyzabc123.*`; Kiểm tra trang có chữ `Không có sản phẩm phù hợp.`; Kiểm tra trang có chữ `Hiển thị 0–0 của 0 kết quả` | ĐK: Ở /SanPham; DL: q=xyzabc123 | Tự động | Phân vùng tương đương |
| `TC_TK_05` | Tìm kiếm với từ khóa rỗng | 1. Enter khi ô tìm kiếm rỗng | Kiểm tra trang không có chữ `Không có sản phẩm phù hợp.`; Kiểm tra trang có chữ `Hiển thị 1–9 của`; Kiểm tra trang không có chữ `Hiển thị 0–0` | ĐK: Ở /SanPham; DL: q="" | Tự động | Phân tích giá trị biên |
| `TC_TK_06` | Tìm kiếm với ký tự đặc biệt | 1. Nhập '@#$%', nhấn Enter | Kiểm tra trang có chữ `Không có sản phẩm phù hợp.`; Kiểm tra trang có chữ `Hiển thị 0–0 của 0 kết quả`; Kiểm tra trang không có chữ `Server Error` | ĐK: Ở /SanPham; DL: q=@#$% | Tự động | Đoán lỗi |
| `TC_TK_07` | Tìm kiếm tiếng Việt không dấu | 1. Nhập 'banh', nhấn Enter | Kiểm tra URL/chuỗi khớp `.*q=banh.*`; Kiểm tra trang có chữ `Không có sản phẩm phù hợp.`; Kiểm tra trang có chữ `Hiển thị 0–0 của 0 kết quả` | ĐK: Ở /SanPham; DL: q=banh | Tự động | Phân vùng tương đương |

### Module: Khách hàng - Sản phẩm (6 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_KH_SP_01` | Lọc, sắp xếp giá tăng dần và phân trang | 1. Vào /SanPham?sort=price_asc&page=2 | Kiểm tra trang không có chữ `Server Error` | ĐK: Có > 9 SP; DL: sort=price_asc, page=2 | Tự động | Bảng quyết định |
| `TC_KH_SP_02` | Xem chi tiết sản phẩm không tồn tại id=999999 | 1. Mở /SanPham/ChiTiet/999999 | Kiểm tra trang không có chữ `Server Error` | ĐK: -; DL: id=999999 | Tự động | Đoán lỗi |
| `TC_KH_SP_03` | Truy cập /SanPham/ChiTiet/abc (id không phải số) | 1. Mở /SanPham/ChiTiet/abc | Kiểm tra trang không có chữ `Server Error` | ĐK: -; DL: id=abc | Tự động | Đoán lỗi |
| `TC_KH_SP_04` | Phân trang /SanPham với page=0, -1, 999 | 1. Mở /SanPham?page=0, -1, 999 | Kiểm tra trang không có chữ `Server Error` | ĐK: -; DL: page=0,-1,999 | Tự động | Phân tích giá trị biên |
| `TC_KH_SP_05` | Mở SP ngừng bán bằng URL trực tiếp | 1. Mở /SanPham/ChiTiet/{id} | Kiểm tra trang không có chữ `Server Error` | ĐK: Có SP ConHoatDong=false; DL: - | Tự động | Đoán lỗi |
| `TC_KH_SP_06` | API /SanPham/GoiYTimKiem trả JSON tối đa 12 SP | 1. Gửi GET /SanPham/GoiYTimKiem?q=a | Kiểm tra trang không có chữ `Server Error` | ĐK: -; DL: q=a | Tự động | Phân tích giá trị biên |

### Module: Khách hàng - Liên hệ (3 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_KH_LH_01` | Gửi phản hồi liên hệ hợp lệ | 1. Mở /LienHe 2. Nhập đủ thông tin 3. Gửi | Kiểm tra trang có chữ `Liên hệ` | ĐK: -; DL: HoTen, Email, NoiDung | Tự động | Phân vùng tương đương |
| `TC_KH_LH_02` | Gửi liên hệ bỏ trống trường bắt buộc | 1. Bỏ trống HoTen, Email, NoiDung 2. Gửi | Kiểm tra trang có chữ `Liên hệ` | ĐK: -; DL: - | Tự động | Phân vùng tương đương |
| `TC_KH_LH_03` | Biên độ dài Nội dung liên hệ 2000 / 2001 ký tự | 1. Nhập 2000 và 2001 ký tự vào NoiDung | Kiểm tra trang có chữ `Liên hệ` | ĐK: -; DL: 2000 / 2001 | Tự động | Phân tích giá trị biên |

### Module: Khách hàng - Tin tức (2 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_KH_TT_01` | Xem chi tiết bài viết Tin tức id=1..4 | 1. Mở /TinTuc/ChiTiet/1..4 | Kiểm tra trang không có chữ `Server Error` | ĐK: -; DL: id=1..4 | Tự động | Phân vùng tương đương |
| `TC_KH_TT_02` | Xem Tin tức không tồn tại id=5 | 1. Mở /TinTuc/ChiTiet/5 | Kiểm tra trang không có chữ `Server Error` | ĐK: -; DL: id=5 | Tự động | Đoán lỗi |

### Module: Khách hàng - Giỏ hàng (19 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_GH_01` | Thêm sản phẩm vào giỏ từ trang chi tiết | 1. Mở /SanPham/ChiTiet/27 2. Thêm vào giỏ | Kiểm tra trang có chữ `Bánh cosy`; Kiểm tra URL/chuỗi khớp `.*/SanPham/ChiTiet/27.*`; Kiểm tra trang có chữ `vào giỏ hàng thành công!` | ĐK: SP id=27 còn hàng (tồn=4); DL: id=27, sl=1 | Tự động | Phân vùng tương đương |
| `TC_GH_02` | Thêm SP giảm giá và kiểm tra cột Đơn giá vs Thành tiền | 1. Thêm id=26 vào giỏ 2. Kiểm tra Đơn giá và Thành tiền | Kiểm tra trang có chữ `Bánh danisa`; Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra trang có chữ `Bánh danisa` | ĐK: SP id=26 giảm 10% (300k->270k); DL: id=26, sl=1 | Tự động | Phân vùng tương đương |
| `TC_GH_03` | Cập nhật số lượng sản phẩm trong giỏ | 1. Đổi SL thành 2 2. Bấm Cập nhật | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra trang có chữ `Bánh danisa`; Kiểm tra trang có chữ `270.000` | ĐK: Có id=26 trong giỏ; DL: soLuong=2 | Tự động | Phân vùng tương đương |
| `TC_GH_04` | Cập nhật số lượng bằng 0 (biên min-1) | 1. Gỡ min/max 2. Nhập 0 và Cập nhật | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '1', 5, FailureHandling.STOP_ON_FAILURE) | ĐK: Có id=26 trong giỏ; DL: soLuong=0 | Tự động | Phân tích giá trị biên |
| `TC_GH_05` | Cập nhật số lượng vượt tồn kho (999 > 30) | 1. Gỡ min/max 2. Nhập 999 và Cập nhật | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '30', 5, FailureHandling.STOP_ON_FAILURE) | ĐK: SP id=26 tồn=30; DL: soLuong=999 | Tự động | Phân tích giá trị biên |
| `TC_GH_06` | Xóa sản phẩm khỏi giỏ hàng | 1. Bấm Xóa | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra phần tử giao diện hiển thị trên trang; Kiểm tra trang có chữ `Giỏ hàng đang trống` | ĐK: Có SP trong giỏ; DL: id=26 | Tự động | Phân vùng tương đương |
| `TC_GH_07` | Thêm sản phẩm vượt tồn kho từ UI (id=27 tồn=4, nhập 5) | 1. Nhập sl=5 2. Thêm vào giỏ | Kiểm tra trang có chữ `Bánh cosy`; Kiểm tra URL/chuỗi khớp `.*/SanPham/ChiTiet/27.*`; Kiểm tra trang có chữ `Không đủ hàng trong kho` | ĐK: SP id=27 tồn=4 (theo DB) (Cần resetStock(27,4) trước khi chạy); DL: id=27, sl=5 | Tự động | Phân tích giá trị biên |
| `TC_GH_07B` | Thêm vượt tồn kho qua URL trực tiếp (id=27&sl=5) | 1. Mở /GioHang/Them?id=27&sl=5 | Kiểm tra URL/chuỗi khớp `.*/SanPham/ChiTiet/27.*`; Kiểm tra trang có chữ `Không đủ hàng trong kho`; Kiểm tra trang có chữ `tồn: 4` | ĐK: SP id=27 tồn=4 (Cần resetStock(27,4) trước khi chạy); DL: id=27, sl=5 | Tự động | Đoán lỗi |
| `TC_GH_08` | Tính tổng tiền nhiều sản phẩm khác nhau | 1. Thêm id=24 (35k) và id=27 (40k) | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra trang có chữ `75.000`; Kiểm tra trang không có chữ `Giỏ hàng đang trống` | ĐK: Giỏ trống; DL: id=24, id=27 | Tự động | Bảng quyết định |
| `TC_GH_09` | Thêm trùng sản phẩm cộng dồn vượt tồn kho (3+3 > 4) | 1. Thêm id=27 sl=3 2. Thêm tiếp id=27 sl=3 | Kiểm tra URL/chuỗi khớp `.*/SanPham/ChiTiet/27.*`; Kiểm tra trang có chữ `Số lượng trong giỏ vượt tồn kho` | ĐK: SP id=27 tồn=4; DL: id=27, sl=3+3 | Tự động | Phân tích giá trị biên |
| `TC_GH_10` | Cập nhật giỏ khi SP bị xóa/ngừng bán | 1. Thêm SP 2. Admin ngừng bán 3. Bấm Cập nhật | Kiểm tra trang không có chữ `Server Error` | ĐK: SP trong giỏ bị ngừng bán; DL: - | Tự động | Đoán lỗi |
| `TC_GH_11` | Thêm trùng SP cộng dồn hợp lệ (id=27 sl=2 rồi sl=1) | 1. Thêm id=27 sl=2 2. Thêm id=27 sl=1 | WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '3', 5, FailureHandling.STOP_ON_FAILURE); Kiểm tra trang có chữ `120.000` | ĐK: SP id=27 tồn=4; DL: id=27, sl=2+1 | Tự động | Phân vùng tương đương |
| `TC_GH_12` | Biên sl = tồn kho (/GioHang/Them?id=27&sl=4) | 1. Mở /GioHang/Them?id=27&sl=4 | WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '4', 5, FailureHandling.STOP_ON_FAILURE); Kiểm tra trang có chữ `160.000` | ĐK: SP id=27 tồn=4 (Cần resetStock(27,4) trước khi chạy); DL: id=27, sl=4 | Tự động | Phân tích giá trị biên |
| `TC_GH_13` | Cập nhật lên tồn+1 (gỡ max bằng JS, id=27 tồn=4 nhập 5) | 1. Gỡ min/max 2. Nhập 5 và Cập nhật | WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '4', 5, FailureHandling.STOP_ON_FAILURE) | ĐK: Có id=27 trong giỏ (Cần resetStock(27,4) trước khi chạy); DL: soLuong=5 | Tự động | Phân tích giá trị biên |
| `TC_GH_14` | Thêm giỏ với sl=0 qua URL | 1. Mở /GioHang/Them?id=27&sl=0 | WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '1', 5, FailureHandling.STOP_ON_FAILURE) | ĐK: -; DL: sl=0 | Tự động | Phân tích giá trị biên |
| `TC_GH_15` | Thêm giỏ với sl=-1 qua URL | 1. Mở /GioHang/Them?id=27&sl=-1 | WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '1', 5, FailureHandling.STOP_ON_FAILURE) | ĐK: -; DL: sl=-1 | Tự động | Phân tích giá trị biên |
| `TC_GH_16` | Cập nhật số lượng âm (-5) trong giỏ | 1. Gỡ min/max 2. Nhập -5 và Cập nhật | WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '1', 5, FailureHandling.STOP_ON_FAILURE) | ĐK: Có id=27 trong giỏ; DL: soLuong=-5 | Tự động | Phân tích giá trị biên |
| `TC_GH_17` | Thêm sản phẩm không tồn tại id=99999 vào giỏ | 1. Mở /GioHang/Them?id=99999&sl=1 | Kiểm tra URL/chuỗi khớp `.*/SanPham.*`; Kiểm tra trang có chữ `Không tìm thấy sản phẩm.` | ĐK: -; DL: id=99999 | Tự động | Đoán lỗi |
| `TC_GH_18` | Thêm đúng số lượng sản phẩm trên UI và giữ nguyên trang Chi tiết | 1. Mở /SanPham/ChiTiet/24 2. Nhập số lượng 3 vào #soLuongMua 3. Bấm Thêm vào giỏ (#btnThemGio) 4. Kiểm tra giữ nguyên URL ChiTiet, badge=3, rồi mở /GioHang | Kiểm tra URL/chuỗi khớp `.*/SanPham/ChiTiet/24.*`; Kiểm tra trang có chữ `vào giỏ hàng thành công!`; WebUI.verifyElementText(badge, '3', FailureHandling.STOP_ON_FAILURE) | ĐK: SP id=24 còn hàng (tồn >= 3); DL: id=24, sl=3 | Tự động | Phân vùng tương đương |

### Module: Khách hàng - Đặt hàng (27 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_DH_01` | Đặt hàng Tiền mặt thành công | 1. Nhập đủ thông tin, tỉnh Lào Cai 2. Xác nhận đặt hàng | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*`; WebUI.verifyElementAttributeValue(findTestObject('Page_t hng  n vt ngon/input_PhiVanChuyen'), 'value', '15000', 5, FailureHandling.STOP_ON_FAILURE) | ĐK: Có id=24 trong giỏ; DL: Lào Cai, TienMat | Tự động | Phân vùng tương đương |
| `TC_DH_02` | Đặt hàng bỏ trống Địa chỉ giao hàng | 1. Bỏ trống DiaChiGiao 2. Xác nhận | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*` | ĐK: Có SP trong giỏ; DL: DiaChiGiao="" | Tự động | Phân vùng tương đương |
| `TC_DH_03` | Đặt hàng không chọn Tỉnh/Thành | 1. JS bỏ chọn TinhThanh 2. Xác nhận | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*` | ĐK: Có SP trong giỏ; DL: TinhThanh="" | Tự động | Phân vùng tương đương |
| `TC_DH_04` | Kiểm tra phí ship Hà Nội (15.000 đ) | 1. Chọn Hà Nội | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*`; Kiểm tra URL/chuỗi khớp `(?s).*15[.,]?000.*` | ĐK: Có SP trong giỏ; DL: Hà Nội | Tự động | Bảng quyết định |
| `TC_DH_05` | Kiểm tra phí ship TP. Hồ Chí Minh (20.000 đ) | 1. Chọn TP. Hồ Chí Minh | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*`; Kiểm tra URL/chuỗi khớp `(?s).*20[.,]?000.*` | ĐK: Có SP trong giỏ; DL: TP. Hồ Chí Minh | Tự động | Bảng quyết định |
| `TC_DH_06` | Truy cập /DonHang/DatHang khi giỏ trống (GET) | 1. Mở /DonHang/DatHang | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra trang có chữ `Giỏ hàng trống.` | ĐK: Giỏ trống; DL: - | Tự động | Đoán lỗi |
| `TC_DH_07` | Nhập Ghi chú vượt 500 ký tự (501) | 1. JS nhập 501 ký tự 2. Xác nhận | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*` | ĐK: Có SP trong giỏ; DL: 501 ký tự | Tự động | Phân tích giá trị biên |
| `TC_DH_09` | Nhập Số điện thoại sai định dạng ('abc') | 1. Nhập SoDienThoai='abc' 2. Xác nhận | Kiểm tra trang không có chữ `Server Error` | ĐK: Có SP trong giỏ; DL: SoDienThoai=abc | Tự động | Đoán lỗi |
| `TC_DH_10` | Giỏ trống ở bước POST /DonHang/DatHang | 1. Xóa giỏ ở tab khác 2. Bấm Xác nhận | Kiểm tra trang không có chữ `Server Error` | ĐK: Mở sẵn DatHang; DL: - | Tự động | Đoán lỗi |
| `TC_DH_11` | Biên địa chỉ giao hàng 255 ký tự (hợp lệ) | 1. Nhập DiaChiGiao đúng 255 ký tự 2. Đặt hàng | Kiểm tra URL/chuỗi khớp `.*/DonHang/HoanTat.*`; Kiểm tra trang có văn bản kỳ vọng | ĐK: Có SP trong giỏ; DL: 255 ký tự | Tự động | Phân tích giá trị biên |
| `TC_DH_12` | Biên địa chỉ giao hàng 256 ký tự (lỗi max) | 1. Nhập DiaChiGiao 256 ký tự 2. Đặt hàng | Kiểm tra trang không có chữ `Server Error` | ĐK: Có SP trong giỏ; DL: 256 ký tự | Tự động | Phân tích giá trị biên |
| `TC_DH_13` | Địa chỉ giao hàng toàn dấu cách | 1. Nhập DiaChiGiao='     ' 2. Đặt hàng | Kiểm tra trang không có chữ `Server Error` | ĐK: Có SP trong giỏ; DL: '     ' | Tự động | Đoán lỗi |
| `TC_DH_14` | Ghi chú đúng 500 ký tự (hợp lệ) | 1. Nhập GhiChu 500 ký tự 2. Đặt hàng | Kiểm tra trang không có chữ `Server Error` | ĐK: Có SP trong giỏ; DL: 500 ký tự | Tự động | Phân tích giá trị biên |
| `TC_DH_15` | Bộ đếm JS 501/500 ký tự và cảnh báo #canhBaoGhiChu | 1. Gõ 501 ký tự vào #oGhiChu | Kiểm tra trang không có chữ `Server Error` | ĐK: Có SP trong giỏ; DL: 501 ký tự | Tự động | Phân tích giá trị biên |
| `TC_DH_16` | Biên TenKhachHang 100 ký tự OK / 101 ký tự lỗi | 1. Test 100 và 101 ký tự | Kiểm tra trang không có chữ `Server Error` | ĐK: Có SP trong giỏ; DL: 100 / 101 | Tự động | Phân tích giá trị biên |
| `TC_DH_17` | Biên SoDienThoai 15 ký tự OK / 16 ký tự lỗi | 1. Test 15 và 16 ký tự | Kiểm tra trang không có chữ `Server Error` | ĐK: Có SP trong giỏ; DL: 15 / 16 | Tự động | Phân tích giá trị biên |
| `TC_DH_18` | Tên trống khi chưa đăng nhập lưu thành 'Khách' | 1. Để trống TenKhachHang 2. Đặt hàng thành công | Kiểm tra trang không có chữ `Server Error` | ĐK: Chưa đăng nhập, có SP trong giỏ; DL: TenKhachHang="" | Tự động | Phân vùng tương đương |
| `TC_DH_19` | Phí ship Lào Cai, Hải Phòng, Bắc Ninh = 15.000 đ | 1. Chọn lần lượt Lào Cai, Hải Phòng, Bắc Ninh | WebUI.verifyElementAttributeValue(findTestObject('Page_t hng  n vt ngon/input_PhiVanChuyen'), 'value', '15000', 5, FailureHandling.STOP_ON_FAILURE) | ĐK: Có SP trong giỏ; DL: Lào Cai, Hải Phòng, Bắc Ninh | Tự động | Bảng quyết định |
| `TC_DH_20` | Phí ship Đà Nẵng, Cần Thơ = 20.000 đ | 1. Chọn lần lượt Đà Nẵng, Cần Thơ | WebUI.verifyElementAttributeValue(findTestObject('Page_t hng  n vt ngon/input_PhiVanChuyen'), 'value', '20000', 5, FailureHandling.STOP_ON_FAILURE) | ĐK: Có SP trong giỏ; DL: Đà Nẵng, Cần Thơ | Tự động | Bảng quyết định |
| `TC_DH_21` | Tổng thanh toán id=27 (40.000) + Hà Nội = 55.000 ở DatHang và HoanTat | 1. Chọn Hà Nội kiểm tra TongTamText=55.000 2. Đặt hàng kiểm tra HoanTat=55.000 | Kiểm tra URL/chuỗi khớp `.*/DonHang/HoanTat.*`; Kiểm tra trang có chữ `55.000` | ĐK: Có id=27 sl=1 trong giỏ; DL: id=27, Hà Nội | Tự động | Bảng quyết định |
| `TC_DH_22` | Server tính lại phí ship khi JS sửa PhiVanChuyen=0 | 1. Dùng JS đổi #PhiVanChuyen thành 0 2. Chọn Hà Nội và đặt hàng | Kiểm tra trang có chữ `55.000` | ĐK: Có id=27 sl=1 trong giỏ; DL: PhiVanChuyen=0 | Tự động | Đoán lỗi |
| `TC_DH_23` | TinhThanh ngoài danh sách (JS thêm option 'ABC') | 1. JS thêm option 'ABC' và chọn 2. Đặt hàng | Kiểm tra trang không có chữ `Server Error` | ĐK: Có SP trong giỏ; DL: TinhThanh=ABC | Tự động | Đoán lỗi |
| `TC_DH_24` | Xóa giỏ hàng sau khi đặt tiền mặt thành công | 1. Đặt hàng tiền mặt thành công 2. Mở /GioHang | Kiểm tra trang có chữ `Giỏ hàng đang trống` | ĐK: Có SP trong giỏ; DL: - | Tự động | Chuyển trạng thái |
| `TC_DH_25` | Đã đăng nhập: form DatHang tự điền tên, SĐT, địa chỉ | 1. Thêm SP vào giỏ 2. Vào /DonHang/DatHang | Kiểm tra trang không có chữ `Server Error` | ĐK: Đã đăng nhập khachtest@doanvat.vn; DL: khachtest@doanvat.vn | Tự động | Phân vùng tương đương |
| `TC_DH_26` | Hết hàng ở bước POST DatHang | 1. Mở sẵn DatHang 2. Admin sửa tồn SP về 0 3. Khách bấm Xác nhận | Kiểm tra trang có chữ `không đủ tồn kho` | ĐK: SP trong giỏ bị giảm tồn về 0 trước khi bấm Xác nhận (Cần resetStock(27,4) trước khi chạy); DL: - | Tự động | Đoán lỗi |
| `TC_DH_27` | Bấm Mua ngay với số lượng hợp lệ chuyển thẳng trang thanh toán | 1. Mở /SanPham/ChiTiet/24 2. Nhập số lượng 2 vào #soLuongMua 3. Bấm Mua ngay (#btnMuaNgay) | Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*`; Kiểm tra trang có chữ `× 2` | ĐK: SP id=24 còn hàng (tồn >= 2); DL: id=24, sl=2 | Tự động | Phân vùng tương đương |
| `TC_DH_28` | Bấm Mua ngay với số lượng vượt tồn kho | 1. Mở /SanPham/ChiTiet/27 2. Bỏ max trên #soLuongMua, nhập 999 3. Bấm Mua ngay (#btnMuaNgay) | Kiểm tra URL/chuỗi khớp `.*/SanPham/ChiTiet/27.*`; Kiểm tra trang có chữ `Không đủ hàng trong kho` | ĐK: SP id=27 tồn < 999; DL: id=27, sl=999 | Tự động | Phân tích giá trị biên |

### Module: Khách hàng - MoMo (7 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_DH_08` | Bấm HỦY GIAO DỊCH trên cổng MoMo | 1. Chọn MoMo -> Xác nhận 2. Bấm HỦY GIAO DỊCH | Kiểm tra URL/chuỗi khớp `.*/GioHang.*`; Kiểm tra URL/chuỗi khớp `.*/DonHang/DatHang.*`; WebUI.waitForElementPresent(findTestObject('Page_Cng thanh ton MoMo/a_backButton'), 30, FailureHandling.STOP_ON_FAILURE) | ĐK: Có SP trong giỏ; DL: MoMo | Tự động | Chuyển trạng thái |
| `TC_MM_01` | Gọi thẳng /Payment/MomoReturn?id={maDh} không qua cổng | 1. Truy cập thẳng /Payment/MomoReturn?id={maDh} | Kiểm tra trang không có chữ `Thanh toán MoMo thành công!` | ĐK: Có đơn MoMo ChuaThanhToan; DL: - | Tự động | Đoán lỗi |
| `TC_MM_02` | IPN MoMo sai chữ ký (POST /Payment/MomoIpn) | 1. Gửi POST JSON tới /Payment/MomoIpn với signature sai | Kiểm tra trang không có chữ `Server Error` | ĐK: Momo:SkipSignature=false; DL: signature=fake | Tự động | Đoán lỗi |
| `TC_MM_03` | IPN hợp lệ nhưng resultCode != 0 (SkipSignature=true hoặc ký đúng) | 1. Gửi POST IPN với resultCode=1006 | Đơn không DaThanhToan, chuyển DaHuy | ĐK: Có đơn MoMo; DL: resultCode=1006 | Thủ công | Bảng quyết định |
| `TC_MM_04` | Thanh toán MoMo thành công trên cổng sandbox | 1. Đặt MoMo -> vào cổng sandbox 2. Quét/xác nhận thanh toán thủ công | Kiểm tra phần tử giao diện hiển thị trên trang | ĐK: Có SP trong giỏ; DL: MoMo | Bán tự động | Phân vùng tương đương |
| `TC_MM_05` | Mua ngay sản phẩm và chọn thanh toán MoMo | 1. Mở /SanPham/ChiTiet/24, bấm Mua ngay 2. Điền thông tin giao hàng, chọn MoMo 3. Bấm Xác nhận đặt hàng | Kiểm tra phần tử giao diện hiển thị trên trang | ĐK: SP id=24 còn hàng, tắt VPN; DL: id=24, HinhThuc=MoMo | Tự động | Bảng quyết định |
| `TC_MM_06` | Tạo lại thanh toán MoMo từ trang HoanTat khi chưa thanh toán | 1. Tạo đơn MoMo sang cổng MoMo 2. Quay lại trang HoanTat 3. Bấm nút Tạo lại thanh toán MoMo (/Payment/MomoCreate) | Kiểm tra phần tử giao diện hiển thị trên trang; Kiểm tra phần tử giao diện hiển thị trên trang; Kiểm tra phần tử giao diện hiển thị trên trang | ĐK: Đơn MoMo đã tạo, chưa thanh toán; DL: id=24, HinhThuc=MoMo | Tự động | Chuyển trạng thái |

### Module: Tồn kho (2 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_TON_01` | Trừ SoLuongTon sau khi đặt hàng (id=27 tồn 4, mua 2 còn 2) | 1. Đặt mua 2 SP id=27 2. Kiểm tra tồn kho ở ChiTiet/27 | Kiểm tra trang có chữ `2` | ĐK: SP id=27 tồn=4 (Cần resetStock(27,4) trước khi chạy); DL: id=27, sl=2 | Tự động | Chuyển trạng thái |
| `TC_TON_02` | Hoàn SoLuongTon khi đơn chuyển DaHuy | 1. Admin đổi đơn sang DaHuy 2. Kiểm tra lại tồn kho ChiTiet/27 | Kiểm tra trang có chữ `4` | ĐK: Đơn vừa đặt 2 SP id=27 (Cần resetStock(27,4) trước khi chạy); DL: trangThai=DaHuy | Tự động | Chuyển trạng thái |

### Module: Khách hàng - VNPay (9 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_VNP_01` | Hủy / thất bại thanh toán trên cổng VNPay | 1. Đặt VNPay -> vào cổng VNPay 2. Hủy giao dịch | Kiểm tra URL/chuỗi khớp `.*sandbox\.vnpay(test|ment)\.vn.*` | ĐK: Có SP trong giỏ; DL: ChuyenKhoan | Tự động | Chuyển trạng thái |
| `TC_VNP_02` | Giả mạo /Vnpay/Return?vnp_TxnRef=...&vnp_ResponseCode=00 | 1. Gọi /Vnpay/Return không có chữ ký hợp lệ | Kiểm tra trang không có chữ `thanh toán thành công` | ĐK: Có đơn VNPay ChuaThanhToan; DL: vnp_ResponseCode=00 | Tự động | Đoán lỗi |
| `TC_VNP_03` | Thanh toán VNPay thành công trên sandbox (thẻ test NCB) | 1. Đặt VNPay -> vào cổng sandbox 2. Nhập thẻ test NCB thủ công | Kiểm tra URL/chuỗi khớp `.*sandbox\.vnpay(test|ment)\.vn.*` | ĐK: Có SP trong giỏ; DL: ChuyenKhoan | Bán tự động | Phân vùng tương đương |
| `TC_VNP_04` | /Vnpay/Return với vnp_SecureHash sai | 1. Gọi /Vnpay/Return?vnp_TxnRef={MaDon}&vnp_ResponseCode=00&vnp_SecureHash=WRONG | Kiểm tra trang không có chữ `Server Error` | ĐK: Có đơn VNPay; DL: vnp_SecureHash=WRONG | Tự động | Đoán lỗi |
| `TC_VNP_05` | Thanh toán VNPay Sandbox bằng thẻ NCB thành công (OTP) | 1. Đặt hàng chọn VNPay (ChuyenKhoan) 2. Chọn Thẻ nội địa -> NCB 3. Nhập thẻ NCB hợp lệ, tên, ngày phát hành, OTP 4. Xác nhận | Kiểm tra URL/chuỗi khớp `.*/DonHang/HoanTat.*`; Kiểm tra trang có chữ `thanh toán thành công` | ĐK: Đã cấu hình Vnpay:HASH_SECRET trong Web.config; DL: Thẻ NCB thành công, NGUYEN VAN A, 07/15, OTP [ĐÃ ẨN] | Tự động | Phân vùng tương đương |
| `TC_VNP_06` | Thanh toán VNPay Sandbox bằng thẻ NCB không đủ số dư | 1. Đặt hàng chọn VNPay 2. Chọn Thẻ nội địa -> NCB 3. Nhập thẻ NCB không đủ số dư | Kiểm tra trang không có chữ `thanh toán thành công` | ĐK: Đã cấu hình Vnpay:HASH_SECRET trong Web.config; DL: Thẻ NCB không đủ số dư, NGUYEN VAN A, 07/15 | Tự động | Đoán lỗi |
| `TC_VNP_07` | Thanh toán VNPay Sandbox bằng thẻ NCB chưa kích hoạt | 1. Đặt hàng chọn VNPay 2. Chọn Thẻ nội địa -> NCB 3. Nhập thẻ NCB chưa kích hoạt | Kiểm tra trang không có chữ `thanh toán thành công` | ĐK: Đã cấu hình Vnpay:HASH_SECRET trong Web.config; DL: Thẻ NCB chưa kích hoạt, NGUYEN VAN A, 07/15 | Tự động | Đoán lỗi |
| `TC_VNP_08` | Thanh toán VNPay Sandbox bằng thẻ NCB bị khóa | 1. Đặt hàng chọn VNPay 2. Chọn Thẻ nội địa -> NCB 3. Nhập thẻ NCB bị khóa | Kiểm tra trang không có chữ `thanh toán thành công` | ĐK: Đã cấu hình Vnpay:HASH_SECRET trong Web.config; DL: Thẻ NCB bị khóa, NGUYEN VAN A, 07/15 | Tự động | Đoán lỗi |
| `TC_VNP_09` | Thanh toán VNPay Sandbox bằng thẻ NCB bị hết hạn | 1. Đặt hàng chọn VNPay 2. Chọn Thẻ nội địa -> NCB 3. Nhập thẻ NCB bị hết hạn | Kiểm tra trang không có chữ `thanh toán thành công` | ĐK: Đã cấu hình Vnpay:HASH_SECRET trong Web.config; DL: Thẻ NCB hết hạn, NGUYEN VAN A, 07/15 | Tự động | Đoán lỗi |

### Module: Bảo mật (4 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_BM_01` | IDOR: Xem trang HoanTat đơn hàng người khác theo id | 1. Mở /DonHang/HoanTat/1 | Kiểm tra trang không có chữ `Mã đơn:` | ĐK: Có đơn id=1; DL: id=1 | Tự động | Đoán lỗi |
| `TC_BM_02` | SQL Injection trên ô tìm kiếm /SanPham?q=... | 1. Tìm "' OR 1=1 --" | Kiểm tra trang có chữ `Không có sản phẩm phù hợp.`; Kiểm tra trang không có chữ `Server Error` | ĐK: Ở /SanPham; DL: q=' OR 1=1 -- | Tự động | Đoán lỗi |
| `TC_BM_03` | XSS trên ô Ghi chú đặt hàng | 1. Nhập <script>alert(1)</script> vào GhiChu 2. Đặt hàng | Kiểm tra URL/chuỗi khớp `.*/DonHang/HoanTat.*` | ĐK: Có SP trong giỏ; DL: <script>alert(1)</script> | Tự động | Đoán lỗi |
| `TC_BM_04` | CSRF: POST /GioHang/CapNhat không có AntiForgeryToken | 1. Gửi POST không kèm token | WebUI.verifyNotMatch(res, '200', false, FailureHandling.STOP_ON_FAILURE) | ĐK: Có SP trong giỏ; DL: - | Tự động | Đoán lỗi |

### Module: UI / Responsive (2 TC)

| ID | Mục đích | Các bước chính | Điểm kiểm tra (Verify/Assert) | Dữ liệu & Điều kiện tiên quyết | Hình thức | Kỹ thuật thiết kế |
|---|---|---|---|---|---|---|
| `TC_BM_05` | Kiểm tra responsive 375px các trang chính | 1. Set viewport 375x812 2. Mở Trang chủ, Sản phẩm, Giỏ hàng | Kiểm tra URL/chuỗi khớp `true` | ĐK: -; DL: 375x812 | Tự động | Phân vùng tương đương |
| `TC_KH_UI_01` | Kiểm tra giao diện Mobile Responsive (375x812) | 1. Đặt viewport 375x812 2. Mở / kiểm tra không tràn ngang và hiện .navbar-toggler 3. Mở /SanPham kiểm tra không tràn ngang và lưới 2 cột (width <= 200px) | Khẳng định `noOverflowHome == true`; Kiểm tra phần tử giao diện hiển thị trên trang; Khẳng định `noOverflowShop == true` | ĐK: Đang chạy web tại baseUrl; DL: 375x812 | Tự động | Đoán lỗi |

## (d) Chi tiết 3 TC thủ công và 2 TC bán tự động

| ID | Loại | Phần script chạy (nếu có) | Phần người kiểm thử phải tự làm |
|---|---|---|---|
| `TC_AD_TK_01` | Thủ công | Không có script Katalon | Tự đăng nhập Admin, mở trang Báo cáo thống kê, bấm Xuất Excel, mở file `.xlsx`/`.csv` tải về để kiểm tra số liệu và font tiếng Việt. |
| `TC_KH_TK_03` | Thủ công | Không có script Katalon | Tự vào Quên mật khẩu, nhập email thật để nhận OTP qua Gmail, sau đó cố tình nhập sai OTP để kiểm tra thông báo lỗi. |
| `TC_MM_03` | Thủ công | Không có script Katalon | Tự giả lập/gửi request IPN MoMo với `resultCode != 0` (cần SecretKey hoặc bật `SkipSignature=true` trong `Web.config`) và kiểm tra DB không ghi `DaThanhToan`. |
| `TC_MM_04` | Bán tự động | `ScriptTC_MM_04.groovy` tự tạo đơn MoMo và mở tới trang cổng MoMo Sandbox | Người dùng tự quét QR / xác nhận thanh toán thành công trên app/cổng MoMo Sandbox rồi quan sát trang kết quả trả về. |
| `TC_VNP_03` | Bán tự động | `ScriptTC_VNP_03.groovy` tự tạo đơn VNPay và mở tới cổng VNPay Sandbox | Người dùng tự chọn Thẻ nội địa NCB, nhập số thẻ test, ngày phát hành, OTP trên sandbox rồi kiểm tra kết quả khi redirect về web. |

## (e) 10 câu hỏi vấn đáp thường gặp & gợi ý trả lời

- **1. Tại sao bộ test chia thành `TS_Smoke` và `TS_Regression`?**  
  *Gợi ý trả lời:* `TS_Smoke` chỉ có 10 TC cốt lõi (đăng nhập, tìm kiếm, giỏ hàng, đặt hàng, phân quyền Admin) chạy khoảng 1-2 phút để kiểm tra nhanh bản build mới có bị sập luồng chính không. `TS_Regression` có 144 TC kiểm tra toàn diện tất cả module trước khi bàn giao.
- **2. Vì sao trong Excel có 147 TC nhưng Katalon `TS_Regression` chỉ chạy 144 TC?**  
  *Gợi ý trả lời:* Vì có 3 TC thủ công (`TC_AD_TK_01`, `TC_KH_TK_03`, `TC_MM_03`) phụ thuộc tải file Excel, OTP Gmail thật hoặc cấu hình IPN thủ công nên không đưa vào Katalon.
- **3. `WebHelpers.groovy` giúp ích gì cho dự án?**  
  *Gợi ý trả lời:* Giúp tái sử dụng code (mở trình duyệt, đăng nhập, thêm giỏ, điền địa chỉ, reset tồn kho, thanh toán VNPay). Khi giao diện form đăng nhập hay đặt hàng đổi ID, chỉ cần sửa 1 chỗ trong `WebHelpers.groovy` hoặc `Object Repository`.
- **4. `TL_Screenshot.groovy` hoạt động lúc nào và có nhược điểm gì?**  
  *Gợi ý trả lời:* Chạy ở `@AfterTestCase` sau mỗi TC; nếu status là `FAILED` hoặc `ERROR` thì chụp màn hình rồi đóng trình duyệt. Nhược điểm là nếu trình duyệt đã bị đóng/crash trước đó (như `TC_DH_08`, `TC_VNP_01`, `TC_VNP_03`) thì `takeScreenshot` không chụp được ảnh.
- **5. `BoundaryData.csv` dùng để làm gì và chạy như thế nào?**  
  *Gợi ý trả lời:* Chứa 8 dòng kiểm tra biên độ dài các trường `DiaChiGiao` (255/256), `GhiChu` (500/501), `TenKhachHang` (100/101), `SoDienThoai` (15/16). `TC_DH_11` đọc file này qua `findTestData('BoundaryData')` để lặp từng dòng và gỡ thuộc tính `maxlength` bằng JS nhằm test validate phía server.
- **6. Tại sao một số TC giỏ hàng/đặt hàng lại gọi `resetStock(27, 4)`?**  
  *Gợi ý trả lời:* Vì các TC test vượt tồn kho cần sản phẩm 27 có đúng 4 sản phẩm trong kho. Gọi `resetStock` giúp TC không bị phụ thuộc kết quả của TC chạy trước đó.
- **7. Nhược điểm lớn nhất của bộ script hiện tại là gì?**  
  *Gợi ý trả lời:* Nhiều TC (khoảng 51 TC Passed) chỉ dùng `verifyTextNotPresent('Server Error', ...)` mà không kiểm tra thông báo thành công hay dữ liệu trong DB, dễ dẫn đến đạt giả (False Positive).
- **8. Tại sao các TC VNPay Sandbox khó tự động hóa 100%?**  
  *Gợi ý trả lời:* Vì cổng sandbox bên thứ ba có thể đổi DOM/XPath, yêu cầu nhập OTP, cần `RETURN_BASE_URL` công khai (ngrok) hoạt động liên tục để redirect về website.
- **9. Làm sao phát hiện được lỗi IDOR (`BUG_06`) bằng Katalon?**  
  *Gợi ý trả lời:* Trong `TC_BM_01_IDOR_HOAN_TAT`, script mở thẳng URL `/DonHang/HoanTat/1` khi chưa đăng nhập và kiểm tra không được hiện `Mã đơn:`. Thực tế web vẫn hiển thị mã đơn nên TC bị Fail, qua đó chứng minh web có lỗ hổng IDOR.
- **10. Tại sao `TC_DH_11` lại bị `ERROR` ngay dòng `findTestData('BoundaryData')`?**  
  *Gợi ý trả lời:* Trong Katalon, `findTestData` cần đường dẫn đầy đủ `'Data Files/BoundaryData'` (hoặc map qua Test Data Binding của Test Suite) chứ truyền `'BoundaryData'` không có thư mục cha sẽ không tìm thấy file.
