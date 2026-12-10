# Kiểm thử tự động website “Ăn vặt ngon” bằng Katalon Studio

README này tổng hợp nội dung chính của báo cáo thực hành chuyên ngành, phiên bản Chương 1–5, đồng thời liên kết đến các gói testcase theo thành viên. Số liệu kết quả chạy được ghi theo lần chạy chính thức ngày 10/12/2026 trong báo cáo; đây là kết quả của lần chạy đó, không phải cam kết trạng thái hiện tại của website.

## Mục lục

1. [Giới thiệu và phạm vi](#1-giới-thiệu-và-phạm-vi)
2. [Yêu cầu và quy tắc nghiệp vụ](#2-yêu-cầu-và-quy-tắc-nghiệp-vụ)
3. [Thiết kế hệ thống và bộ kiểm thử](#3-thiết-kế-hệ-thống-và-bộ-kiểm-thử)
4. [Cài đặt, phân công và cách chạy](#4-cài-đặt-phân-công-và-cách-chạy)
5. [Kết quả kiểm thử và đánh giá](#5-kết-quả-kiểm-thử-và-đánh-giá)
6. [Gói testcase theo thành viên](#6-gói-testcase-theo-thành-viên)

## 1. Giới thiệu và phạm vi

### 1.1. Đối tượng kiểm thử

Đối tượng là website bán đồ ăn vặt **“Ăn vặt ngon”**, xây dựng bằng ASP.NET MVC 5. Website phục vụ khách vãng lai, khách hàng đã đăng nhập và quản trị viên; hỗ trợ đặt hàng tiền mặt, thanh toán MoMo và VNPay ở môi trường sandbox. Môi trường được mô tả trong báo cáo là website chạy cục bộ tại `http://localhost:61445`, dùng SQL Server LocalDB với cơ sở dữ liệu `DoAnVatA3`.

Kiểm thử tập trung vào các luồng nối tiếp nhau như tìm sản phẩm, thêm giỏ hàng, đặt hàng, thanh toán, quản trị đơn hàng và tồn kho. Lỗi ở một bước có thể làm sai dữ liệu hoặc trạng thái ở bước tiếp theo; vì vậy nhóm dùng Katalon để chạy lại cùng kịch bản và lưu kết quả, log, ảnh khi lỗi.

### 1.2. Công cụ được khảo sát và lựa chọn

Báo cáo khảo sát Katalon Studio, Selenium WebDriver, Playwright và Cypress. Bảng dưới tóm tắt so sánh theo nội dung báo cáo; đánh giá “phù hợp với nhóm” là đánh giá của nhóm tại thời điểm khảo sát.

| Công cụ | Hình thức và ngôn ngữ | Điểm phù hợp với đề tài | Hạn chế được ghi trong báo cáo |
|---|---|---|---|
| Katalon Studio | IDE tích hợp, Groovy/Java hoặc keyword | Có sẵn Object Repository, keyword, Data Binding, Test Suite và báo cáo HTML; phù hợp với nhóm cần đóng gói nhiều testcase trong thời gian ngắn | Bản Free được báo cáo ghi nhận không có CI/chạy song song và giới hạn 10 suite tĩnh |
| Selenium WebDriver | Thư viện điều khiển trình duyệt; Java, Python, C#, Ruby, JavaScript | Mã nguồn mở, hỗ trợ nhiều trình duyệt | Cần tự dựng khung test, quản lý dữ liệu và báo cáo |
| Playwright | Framework có test runner; Node.js, Python, C#, Java | Hỗ trợ Chromium, Firefox, WebKit và tự chờ phần tử sẵn sàng | Cần lập trình bằng ngôn ngữ chính của framework |
| Cypress | Framework chạy trong trình duyệt; JavaScript/TypeScript | Có test runner riêng | Báo cáo ghi nhận chỉ dùng JavaScript/TypeScript và một trình duyệt mỗi lần |

Nhóm chọn Katalon vì công cụ tích hợp sẵn các thành phần phục vụ quản lý testcase, tái sử dụng keyword và xuất báo cáo; môi trường của đề tài chỉ cần chạy Chrome trên một máy cục bộ. Trong quá trình làm, nhóm từng xử lý lỗi tương thích WebDriver sau khi Chrome tự cập nhật bằng chức năng cập nhật WebDriver của Katalon.

### 1.3. Mục tiêu và tiến độ

| Mục tiêu trong báo cáo | Chỉ số hoặc sản phẩm | Hạn hoàn thành |
|---|---|---|
| Thiết kế bộ testcase cho các nhóm chức năng | Ít nhất 140 testcase, có mã, dữ liệu vào, kết quả mong đợi và độ ưu tiên | 25/09/2026 |
| Viết script bằng Katalon Studio | Ít nhất 95% testcase có script chạy được | 01/10/2026 |
| Chạy test và lưu kết quả | Mỗi testcase đã chạy có trạng thái, log và ảnh | 06/11/2026 |
| Ghi nhận lỗi | Có mã lỗi, mức độ, bước tái hiện và phân loại website/script | 07/12/2026 |
| Đóng gói để chạy lại | Repo có README, dữ liệu mẫu, hướng dẫn và tag v1.0 | 09/12/2026 |

Đề tài được thực hiện trong 13 tuần, từ 14/09/2026 đến 11/12/2026. Báo cáo ghi nhận 147 testcase được thiết kế; 144 testcase có script Katalon, đạt 98% so với mục tiêu tối thiểu 95%.

### 1.4. Phạm vi và giả định

| Trong phạm vi | Ngoài phạm vi |
|---|---|
| Kiểm thử chức năng qua giao diện trên Chrome; kiểm thử hệ thống kiểu hộp đen có tham chiếu mã nguồn khi thiết kế | Kiểm thử đơn vị, kiểm thử mã nguồn, hiệu năng và tải |
| Quản trị: sản phẩm, đơn hàng, phân quyền, người dùng, danh mục, phiếu nhập, liên hệ, thống kê | Kiểm thử trên nhiều trình duyệt hoặc thiết bị di động thật |
| Khách hàng: tài khoản, tìm kiếm, sản phẩm, giỏ hàng, đặt hàng, liên hệ, tin tức | Thanh toán thật bằng tiền thật |
| MoMo/VNPay sandbox, tồn kho, bảo mật cơ bản và responsive | Chạy tự động trên CI/CD |

Các giả định của lần kiểm thử: website chạy trên máy cục bộ; tài khoản, sản phẩm và đơn hàng là dữ liệu giả lập; cổng thanh toán dùng tài khoản sandbox. Bước cần nhận OTP hoặc xác nhận trên ứng dụng được xếp bán tự động hoặc thủ công.

## 2. Yêu cầu và quy tắc nghiệp vụ

### 2.1. Tác nhân

| Tác nhân | Quyền chính | Giới hạn được nêu trong báo cáo |
|---|---|---|
| Khách vãng lai | Xem, tìm kiếm sản phẩm; xem tin tức/chính sách; gửi liên hệ; dùng giỏ; đặt hàng; đăng ký, đăng nhập, quên mật khẩu | Bị chặn khỏi `/Admin` và `/BaoCao` |
| Khách hàng đã đăng nhập | Quyền của khách vãng lai; thông tin người nhận có thể tự điền; đơn gắn với tài khoản | Không vào được khu quản trị; tài khoản bị khóa không đăng nhập được |
| Quản trị viên | Quản lý danh mục, sản phẩm, phiếu nhập, đơn hàng, người dùng, liên hệ và báo cáo | Không xóa tài khoản quản trị hoặc tự xóa chính mình |

Báo cáo nêu cơ sở dữ liệu chỉ có hai vai trò `KhachHang` và `QuanTri`; khách vãng lai là người chưa đăng nhập, không phải một vai trò lưu trong cơ sở dữ liệu. Phân hệ quản trị được bảo vệ bằng bộ lọc `QuanTriAuthorize`.

### 2.2. Yêu cầu chức năng và số testcase truy vết

Các mã testcase dưới đây được rút gọn theo cách ghi trong ma trận của báo cáo. Tổng các yêu cầu chức năng và hai yêu cầu phi chức năng có testcase là 147.

| Mã | Module và chức năng | Số TC | Mã testcase theo ma trận |
|---|---|---:|---|
| FR-01 | Tài khoản: đăng ký, đăng nhập, đăng xuất, quên mật khẩu OTP | 17 | TC_DN_01, 03, 05–07, 09; TC_KH_DK_01–07; TC_KH_TK_01–04 |
| FR-02 | Tìm kiếm theo từ khóa và gợi ý tối đa 12 sản phẩm | 7 | TC_TK_01–07 |
| FR-03 | Danh sách, lọc, sắp xếp, phân trang 9 sản phẩm/trang và chi tiết sản phẩm | 6 | TC_KH_SP_01–06 |
| FR-04 | Giỏ hàng: thêm, sửa số lượng, xóa; lưu trong Session | 19 | TC_GH_01–07, 07B, 08–18 |
| FR-05 | Đặt hàng: thông tin giao hàng, phí ship, tạo đơn, trang hoàn tất | 27 | TC_DH_01–07, 09–28 |
| FR-06 | Tạo yêu cầu và nhận kết quả thanh toán MoMo | 7 | TC_DH_08; TC_MM_01–06 |
| FR-07 | Tạo yêu cầu và nhận kết quả thanh toán VNPay | 9 | TC_VNP_01–09 |
| FR-08 | Biểu mẫu liên hệ phía khách hàng | 3 | TC_KH_LH_01–03 |
| FR-09 | Tin tức và chính sách | 2 | TC_KH_TT_01–02 |
| FR-10 | Phân quyền, chặn người không phải quản trị vào trang quản trị | 6 | TC_DN_02, 04, 08; TC_AD_PQ_01–03 |
| FR-11 | Quản trị sản phẩm: thêm, sửa, ẩn/hiện, xóa, tải ảnh | 13 | TC_AD_SP_01–13 |
| FR-12 | Quản trị danh mục; không xóa danh mục còn sản phẩm | 3 | TC_AD_DM_01–03 |
| FR-13 | Quản trị đơn hàng: xem, cập nhật trạng thái, xóa | 10 | TC_AD_DH_01–10 |
| FR-14 | Quản lý người dùng: khóa/mở khóa, xóa tài khoản khách | 4 | TC_AD_ND_01–04 |
| FR-15 | Quản trị phiếu nhập nhiều dòng và xóa phiếu | 3 | TC_AD_PN_01–03 |
| FR-16 | Quản trị liên hệ: xem, đánh dấu đã đọc, xóa | 2 | TC_AD_LH_01–02 |
| FR-17 | Thống kê doanh thu/nhập xuất và xuất Excel | 1 | TC_AD_TK_01 |
| FR-18 | Tồn kho: trừ khi đặt hàng, cộng khi nhập, hoàn khi hủy | 2 | TC_TON_01–02 |
| NFR-01 | Bảo mật cơ bản | 4 | TC_BM_01–04 |
| NFR-02 | Giao diện trên màn hình nhỏ | 2 | TC_BM_05, TC_KH_UI_01 |

### 2.3. Luồng nghiệp vụ trọng tâm

**Đặt hàng:** khách nhập thông tin nhận hàng và chọn hình thức thanh toán. Website tính phí giao hàng theo tỉnh, kiểm tra tồn từng sản phẩm, tạo đơn ở trạng thái “Chờ duyệt, chưa thanh toán” và tạo các dòng chi tiết. Cơ sở dữ liệu trừ tồn kho. Với tiền mặt, giỏ hàng được xóa và khách được chuyển tới trang hoàn tất. Nếu giỏ trống, tồn kho không đủ hoặc dữ liệu form sai, đơn không được tạo và website cần báo lỗi.

**Thanh toán trực tuyến:** website tạo và ký yêu cầu rồi chuyển khách sang MoMo hoặc VNPay sandbox. Kết quả trả về phải được xác thực trước khi tin dùng; chỉ giao dịch thành công mới được đánh dấu đã thanh toán. Khách hủy hoặc giao dịch lỗi thì không được ghi đã thanh toán và trang kết quả không được báo đặt hàng thành công. Phần kiểm tra thực tế được tổng hợp ở mục 5.

**Quản trị sản phẩm:** admin nhập thông tin và ảnh. Báo cáo ghi các định dạng ảnh được nhận là JPG, JPEG, PNG, GIF, WEBP; dữ liệu giá âm, giảm giá ngoài 0–100% và tồn kho âm phải bị từ chối. Sản phẩm bị ẩn hoặc xóa khi đang có trong giỏ không được làm hỏng giỏ hàng.

### 2.4. Quy tắc nghiệp vụ

| Nhóm | Quy tắc được dùng làm cơ sở thiết kế testcase |
|---|---|
| Tài khoản | Email không trùng; mật khẩu 4–100 ký tự; tài khoản khóa không đăng nhập được; OTP 6 chữ số, hiệu lực 10 phút |
| Phí giao hàng | 15.000đ cho 21 tỉnh miền Bắc; 20.000đ cho các tỉnh còn lại |
| Sản phẩm | Giảm giá từ 0 đến 100%; tồn kho không âm; báo cáo không có mã giảm giá, chỉ có giảm theo sản phẩm |
| Giỏ hàng | Số lượng lớn hơn 0; dữ liệu giỏ lưu trong Session và mất khi phiên kết thúc |
| Đơn hàng | Trạng thái: Chờ duyệt, Đã xác nhận, Đang giao, Đã giao, Đã hủy; hình thức: tiền mặt, chuyển khoản, MoMo; trạng thái thanh toán: chưa thanh toán/đã thanh toán |
| Quản trị | Không xóa danh mục còn sản phẩm; không xóa tài khoản admin hoặc tự xóa tài khoản đang đăng nhập |
| Tồn kho | Báo cáo mô tả ba trigger: trừ tồn khi thêm chi tiết đơn, cộng tồn khi thêm chi tiết phiếu nhập, hoàn tồn khi đơn chuyển sang Đã hủy |

### 2.5. Yêu cầu phi chức năng

| Mã | Yêu cầu | Cách kiểm tra theo báo cáo |
|---|---|---|
| NFR-01 | Bảo mật cơ bản: phân quyền, IDOR, SQL Injection, XSS, CSRF và dữ liệu đầu vào | TC_BM_01–04 và testcase phân quyền FR-10 |
| NFR-02 | Giao diện dùng được trên màn hình nhỏ | TC_BM_05, TC_KH_UI_01 |
| NFR-03 | Mỗi testcase chạy độc lập, không phụ thuộc thứ tự | Tự chuẩn bị dữ liệu nhạy cảm và đặt lại tồn kho trước khi kiểm tra |
| NFR-04 | Có thể chạy lặp lại sau khi khôi phục dữ liệu | Dùng dữ liệu test cố định và đặt lại tồn kho |
| NFR-05 | Có báo cáo và bằng chứng khi lỗi | Báo cáo HTML Katalon và ảnh chụp tự động |
| NFR-06 | Dễ bảo trì | Dùng chung keyword và Object Repository, hạn chế mã lặp |
| NFR-07 | Dữ liệu thử nghiệm, không dùng khóa thanh toán thật trong bộ Katalon | Tài khoản là dữ liệu giả lập; báo cáo ghi mật khẩu test vẫn còn trong script |

Mỗi testcase có một trong bốn mức ưu tiên: Rất cao 30, Cao 57, Trung bình 48, Thấp 12. Báo cáo xếp các luồng liên quan đến tiền và dữ liệu người dùng như thanh toán, đặt hàng, tồn kho, phân quyền vào nhóm ưu tiên cao.

## 3. Thiết kế hệ thống và bộ kiểm thử

### 3.1. Công nghệ và kiến trúc

| Thành phần | Phiên bản/nội dung trong báo cáo | Vai trò |
|---|---|---|
| Website | ASP.NET MVC 5, .NET Framework 4.8.1 | Website được kiểm thử |
| Truy cập dữ liệu | Entity Framework 6 | Làm việc với cơ sở dữ liệu |
| Giao diện | Bootstrap 5 | Giao diện web |
| Cơ sở dữ liệu | SQL Server 2025 Express LocalDB, DoAnVatA3, 13 bảng | Dữ liệu nghiệp vụ và dữ liệu test |
| Katalon Studio | 11.7.0 | Tạo và chạy testcase |
| Java/Groovy | OpenJDK 21.0.12, Groovy 3.0 tích hợp | Viết script |
| Trình duyệt | Chrome 158.0.8127.108; ChromeDriver 158.0.8127.91 | Môi trường chạy ghi trong báo cáo |
| Hệ điều hành | Windows 11 64-bit | Máy chạy website, DB và Katalon |

Mã nguồn website được mô tả theo các phần Controllers, Models, Views, Filters, Helpers và Services; Services chứa phần gọi MoMo/VNPay. Mã website nằm trong [A3/A3_MVC_ASP](A3/A3_MVC_ASP/A3_MVC_ASP/). Bộ kiểm thử là kiểm thử hộp đen qua giao diện ở mức hệ thống, có tham chiếu mã nguồn khi thiết kế testcase.

### 3.2. Tổ chức dự án Katalon

Theo báo cáo, dự án đầy đủ có 144 file testcase và 144 script Groovy trong bảy nhóm nghiệp vụ, 58 đối tượng giao diện trong Object Repository, 11 hàm trong WebHelpers, BoundaryData cho Data Binding, profile default và listener chụp ảnh lỗi/đóng trình duyệt sau mỗi testcase.

| Nhóm thư mục testcase | Số testcase |
|---|---:|
| Admin | 38 |
| Bảo mật | 5 |
| Giỏ hàng | 19 |
| Khách hàng | 12 |
| Tìm kiếm | 7 |
| Đăng nhập | 19 |
| Đặt hàng | 44 |
| **Tổng có script** | **144** |

Các nhóm phân công chi tiết ở mục 4.2. Mỗi testcase có một mô tả trong Test Cases và một script Groovy cùng cấu trúc trong Scripts. Các phần tử giao diện được lưu trong Object Repository hoặc được tạo trực tiếp trong script. TL_Screenshot chụp bằng chứng khi testcase lỗi; WebHelpers gom các thao tác dùng chung.

### 3.3. Suite trong dự án nguồn theo báo cáo

| Suite/collection | Số testcase | Phạm vi |
|---|---:|---|
| TS_Smoke | 10 | Luồng cốt lõi, chạy trước |
| TS_Admin | 38 | Phân hệ quản trị |
| TS_KhachHang | 85 | Phân hệ khách hàng và tồn kho |
| TS_ThanhToan | 15 | MoMo và VNPay |
| TS_BaoMat | 6 | Bảo mật và responsive |
| TS_Regression | 144 | 142 tự động và 2 bán tự động; không gồm 3 case thủ công |
| TS_ChayLai | 26 | Case đã chỉnh sửa sau lần chạy đầu |
| TSC_All | 4 suite | Chạy tuần tự TS_Admin, TS_KhachHang, TS_ThanhToan, TS_BaoMat; tổng 144 testcase |

### 3.4. Cơ sở dữ liệu và dữ liệu kiểm thử

Báo cáo nêu dữ liệu test gồm ba tài khoản giả lập (một quản trị viên, hai khách hàng) và bốn sản phẩm cố định. DoAnVatA3 có 13 bảng; phần thiết kế tập trung vào các bảng có ảnh hưởng trực tiếp đến testcase: NguoiDung, SanPham, DanhMuc, DonHang, ChiTietDonHang, PhieuNhap, ChiTietPhieuNhap và ThanhToan.

| Loại ràng buộc | Nội dung | Ảnh hưởng tới kiểm thử |
|---|---|---|
| CHECK | Vai trò chỉ là KhachHang hoặc QuanTri | Phân quyền có hai nhóm tài khoản |
| CHECK | Giảm giá 0–100; tồn kho không âm; số lượng lớn hơn 0 | Kiểm tra giá trị biên sản phẩm/giỏ hàng |
| CHECK | Trạng thái đơn, hình thức và trạng thái thanh toán thuộc tập giá trị cố định | Kiểm tra đổi trạng thái đơn |
| UNIQUE | Email người dùng | Kiểm tra đăng ký trùng email |
| Trigger trg_SauDatHang | Trừ tồn khi thêm chi tiết đơn | Đặt hàng làm thay đổi tồn kho |
| Trigger trg_SauNhapKho | Cộng tồn khi thêm chi tiết phiếu nhập | Phiếu nhập làm tăng tồn |
| Trigger trg_HuyDonHang | Hoàn tồn khi đơn chuyển sang Đã hủy | Kiểm tra hủy đơn và tồn kho |

Báo cáo lưu ý logic tồn kho nằm trong trigger, không nằm trong mã C#; testcase cần kiểm tra tồn thật trên giao diện hoặc cơ sở dữ liệu và đặt lại dữ liệu trước khi chạy.

| Mã SP | Sản phẩm | Giá gốc | Giảm giá | Dùng trong testcase |
|---|---|---:|---:|---|
| 24 | Bánh Bông Lan Hura 25g | 35.000đ | 0% | Đặt hàng, MoMo, VNPay, Mua ngay |
| 25 | Snack oshi cà chua | 5.000đ | 0% | Giỏ hàng, sản phẩm phụ |
| 26 | Bánh danisa 908g | 300.000đ | 10% | Giá sau giảm 270.000đ, đổi số lượng |
| 27 | Bánh cosy | 40.000đ | 0% | Giỏ hàng, tồn kho, biên số lượng |

BoundaryData có 8 dòng cho bốn trường: địa chỉ 255/256 ký tự, ghi chú 500/501, tên khách hàng 100/101 và số điện thoại 15/16. TC_DH_11 đọc từng dòng, tạo dữ liệu độ dài tương ứng rồi kiểm tra kết quả trả về. Tệp CSV và DAT có trong gói Hoàng: [BoundaryData.csv](Katalon/Hoang/Data%20Files/BoundaryData.csv) và [BoundaryData.dat](Katalon/Hoang/Data%20Files/BoundaryData.dat).

### 3.5. Độc lập dữ liệu và kỹ thuật thiết kế testcase

Đơn hàng làm giảm tồn kho nên có thể ảnh hưởng testcase chạy sau. Báo cáo nêu các testcase nhạy cảm với tồn kho là TC_AD_DH_03, TC_GH_07, TC_GH_07B, TC_GH_12, TC_GH_13, TC_DH_26, TC_TON_01 và TC_TON_02; các case này gọi resetStock ở đầu kịch bản. Test tạo dữ liệu mới như TC_AD_SP_01 đặt tên theo thời gian để tránh trùng. Đơn hàng chạy test chưa được xóa tự động; trước hồi quy tồn kho được nâng lên vì một lượt chạy trừ khoảng 18–22 đơn vị của sản phẩm 24.

| Kỹ thuật | Ví dụ trong báo cáo | Mục đích |
|---|---|---|
| Phân vùng tương đương | TC_DH_09 nhập “abc” vào số điện thoại | Đại diện vùng dữ liệu không hợp lệ |
| Giá trị biên | TC_DH_11; TC_GH_07; TC_GH_13 | Kiểm tra sát giới hạn độ dài/tồn kho |
| Bảng quyết định | TC_DH_01, TC_DH_08, TC_VNP_05–09 | Đối chiếu hình thức thanh toán và kết quả giao dịch |
| Chuyển trạng thái | TC_AD_DH_05, TC_AD_DH_06 | Chặn chuyển trạng thái đơn không hợp lệ |
| Đoán lỗi | TC_BM_01, TC_BM_02, TC_VNP_02 | Thử IDOR, chuỗi SQL injection và chữ ký giả |

Bộ testcase có ba sơ đồ tuần tự cho đặt hàng tiền mặt (TC_DH_01), hủy MoMo (TC_DH_08) và phân quyền (TC_AD_PQ_01). Website và bộ Katalon không gọi AI khi chạy; AI chỉ được nhóm sử dụng bên ngoài để hỗ trợ thiết kế testcase, sửa script và phân tích.

## 4. Cài đặt, phân công và cách chạy

### 4.1. Môi trường và cấu trúc

Báo cáo mô tả việc chạy website, LocalDB và Katalon trên cùng một máy Windows 11. Các tệp chính của dự án Katalon gồm Test Cases, Scripts, Object Repository, Keywords/vn/doanvat/WebHelpers.groovy, Data Files, Profiles/default.glbl, Test Listeners/TL_Screenshot.groovy và Test Suites.

WebHelpers có 11 hàm dùng chung. openAndGo được báo cáo ghi nhận là được 111 testcase gọi; resetStock đăng nhập quản trị và đặt lại tồn kho qua form sửa sản phẩm. Listener chụp ảnh khi testcase lỗi và đóng trình duyệt sau testcase.

### 4.2. Phân công module và bộ testcase

| Thành viên | Mã sinh viên | Phạm vi testcase theo báo cáo | Katalon | Thủ công | Gói testcase |
|---|---|---|---:|---|---|
| **Nguyễn Huy Hoàng** | 237480201013 | Đơn hàng COD (28), VNPay (9), MoMo (5), tồn kho (2), bảo mật (5) | 49 | TC_MM_03: xác nhận giao dịch trên ứng dụng MoMo | [TS_Hoang](Katalon/Hoang/README.md) |
| **Nguyễn Thùy Dung** | 237480201004 | Đăng nhập/đăng ký/tài khoản (19), admin danh mục/liên hệ (5) | 24 | TC_KH_TK_03: nhận OTP qua email | [TS_Dung](Katalon/Dung/README.md) |
| **Nguyễn Hà Anh** | 237480201001 | Giỏ hàng (19), admin người dùng (4); thống kê không có testcase Katalon | 23 | TC_AD_TK_01: xuất Excel thống kê | [TS_HaAnh](Katalon/HaAnh/README.md) |
| **Nguyễn Hồng Hà** | 237480201009 | Admin đơn hàng (10), sản phẩm (13) | 23 | Không có testcase thủ công trong bảng phân công | [TS_HongHa](Katalon/HongHa/README.md) |
| **Lê Xuân Mạnh** | 237480201043 | Tìm kiếm (7), chức năng khách hàng (12), admin phiếu nhập/phân quyền (6) | 25 | Không có testcase thủ công trong bảng phân công | [TS_Manh](Katalon/Manh/README.md) |
| **Tổng** |  |  | **144** | **3** | **147 testcase thiết kế** |

142 testcase chạy hoàn toàn tự động. TC_MM_04 và TC_VNP_03 là bán tự động: script đưa tới cổng thanh toán, người chạy nhập mã xác nhận. Ba testcase thủ công không có tệp trong dự án Katalon: TC_AD_TK_01, TC_KH_TK_03 và TC_MM_03.

### 4.3. Cách chạy được mô tả trong báo cáo

1. Bảo đảm LocalDB DoAnVatA3 hoạt động và website được khởi động tại `http://localhost:61445` bằng Visual Studio/IIS Express.
2. Mở project Katalon KiemThu_DoAnVat.prj với profile default.
3. Chạy TS_Smoke để kiểm tra nhanh luồng chính.
4. Chạy TS_Regression hoặc TSC_All để kiểm tra hồi quy; TS_ChayLai dùng cho 26 testcase đã chỉnh sửa.

**Lưu ý về nội dung repo công khai:** báo cáo mô tả project nguồn có TSC_All và các suite tổng hợp. Repo GitHub hiện đóng gói testcase theo từng thành viên dưới Katalon/; năm tệp suite trong repo là TS_Hoang, TS_Dung, TS_HaAnh, TS_HongHa và TS_Manh. Các suite tổng hợp TS_Admin, TS_KhachHang, TS_ThanhToan, TS_BaoMat và collection TSC_All không có trong các gói thành viên hiện được công bố. Hãy dùng project Katalon đầy đủ có TSC_All khi muốn tái hiện số liệu chạy toàn bộ trong báo cáo.

## 5. Kết quả kiểm thử và đánh giá

### 5.1. Tiêu chí và lần chạy chính thức

Đạt khi kết quả thực tế khớp expected. Failed là script chạy đến bước assert nhưng giá trị không khớp; Error là script không tới được bước assert, ví dụ không đọc được dữ liệu hoặc trình duyệt chưa mở. Báo cáo gộp Failed và Error thành không đạt khi tính tỷ lệ.

Lần chạy chính thức trong báo cáo bắt đầu 10:16 và kết thúc 10:32 ngày 10/12/2026, thời gian 16 phút 38 giây. Có 130 Đạt, 13 Failed và 1 Error trên 144 testcase; tỷ lệ đạt 90,3%.

| Suite | Tổng | Đạt | Failed | Error | Tỷ lệ đạt | Thời gian |
|---|---:|---:|---:|---:|---:|---|
| TS_Admin | 38 | 38 | 0 | 0 | 100% | 3 phút 12 giây |
| TS_KhachHang | 85 | 73 | 11 | 1 | 85,9% | 9 phút 1 giây |
| TS_ThanhToan | 15 | 13 | 2 | 0 | 86,7% | 2 phút 35 giây |
| TS_BaoMat | 6 | 6 | 0 | 0 | 100% | 29 giây |
| **Tổng** | **144** | **130** | **13** | **1** | **90,3%** | **16 phút 38 giây** |

### 5.2. Diễn biến bốn lần chạy TSC_All

| Lần | Thời điểm | Số testcase | Đạt | Không đạt và lỗi | Tỷ lệ đạt |
|---:|---|---:|---:|---:|---:|
| 1 | 09/12/2026, 22:55 | 137 | 120 | 17 | 87,6% |
| 2 | 10/12/2026, 08:03 | 144 | 128 | 16 | 88,9% |
| 3 | 10/12/2026, 09:18 | 144 | 122 | 22 | 84,7% |
| 4 | 10/12/2026, 10:16 | 144 | 130 | 14 | 90,3% |

Lần 1 thiếu 7 testcase thanh toán trong TS_ThanhToan; từ lần 2 suite có đủ 144. Kết quả không tăng đều: lần 3 có 22 case không đạt, lần 4 còn 14. TC_DH_09 tạo mã đơn tăng từ 1104 ở lần 1 lên 1185 ở lần cuối, cho thấy dữ liệu đơn hàng được giữ lại giữa các lần chạy; báo cáo cũng ghi mỗi lượt toàn bộ làm giảm tồn sản phẩm 24 khoảng 18–22 đơn vị.

### 5.3. Các testcase không đạt ở lần chạy cuối

| Mã testcase | Kết quả mong đợi | Kết quả thực tế được ghi trong báo cáo | Nhóm lỗi |
|---|---|---|---|
| TC_GH_02 | Đơn giá sản phẩm 300.000đ giảm 10% hiển thị 270.000đ | Cột Đơn giá hiện 300.000đ | L05 |
| TC_GH_07 | Sản phẩm 27, số lượng 5 khi tồn 4 phải báo không đủ hàng | Không thấy thông báo | L07 |
| TC_GH_07B | Gọi trực tiếp thêm giỏ với id=27, sl=5, tồn 4 phải báo không đủ hàng | Không thấy thông báo | L07 |
| TC_GH_09 | Thêm lặp sản phẩm để tổng lượng vượt tồn phải báo lỗi | Không thấy thông báo | L07 |
| TC_GH_13 | Cập nhật số lượng 5 khi tồn 4 thì số lượng về 4 | Giá trị vẫn là 5 | L07 |
| TC_TK_01 | Hiện thống kê 1–1 của 1 kết quả | Không thấy dòng thống kê | L09 |
| TC_TK_02 | Hiện thống kê 1–9 của 9 kết quả | Không thấy dòng thống kê | L09 |
| TC_TK_03 | Từ khóa viết hoa vẫn hiện thống kê 1–1 | Không thấy dòng thống kê | L09 |
| TC_TK_05 | Từ khóa rỗng hiện dòng thống kê kết quả | Không thấy dòng thống kê | L09 |
| TC_DH_09 | Từ chối số điện thoại “abc”, không tạo đơn | Tạo đơn và vào HoanTat/1185 | L04 |
| TC_DH_11 | Chạy lần lượt dữ liệu biên trong BoundaryData | Error: BrowserNotOpenedException | Lỗi script |
| TC_DH_23 | Từ chối tỉnh/thành “ABC”, không tạo đơn | Tạo đơn và vào HoanTat/1188 | L04 |
| TC_VNP_02 | Return VNPay không có chữ ký phải từ chối | Hiện “thanh toán thành công” | L01 |
| TC_VNP_04 | Return VNPay có chữ ký sai phải từ chối | Hiện “thanh toán thành công” | L01 |

### 5.4. Phân loại lỗi theo nguyên nhân và tình trạng

| Mã lỗi | Testcase | Mức độ trong báo cáo | Tình trạng lần cuối | Nhận xét được ghi trong báo cáo |
|---|---|---|---|---|
| L01 | TC_VNP_02, TC_VNP_04 | Cao | Còn tồn tại | VnpayController.Return đọc mã phản hồi nhưng không gọi VerifyReturn để xác minh chữ ký |
| L02 | TC_DH_08 | Cao | Đã đạt ở lần cuối | Lần đầu MoMo ghi nhận thành công dù khách hủy; báo cáo nêu PaymentController đánh dấu thanh toán theo tùy chọn Web.config mà không xét mã kết quả. Case đạt ở lần chạy cuối |
| L03 | TC_BM_01 | Cao | Đã đạt ở lần cuối | Kiểm tra truy cập đơn người khác qua URL; báo cáo mô tả việc tin mã đơn từ trình duyệt mà không xác minh lại ở máy chủ, và ghi đã khắc phục |
| L04 | TC_DH_09, TC_DH_23 | Trung bình | Còn tồn tại | ViewModelsForms chỉ giới hạn độ dài số điện thoại; DonHangController không đối chiếu tỉnh/thành với danh sách hợp lệ |
| L05 | TC_GH_02 | Trung bình | Còn tồn tại | Cột Đơn giá hiện giá gốc trong khi Thành tiền đã tính giá sau giảm |
| L06 | TC_AD_SP_04 | Trung bình | Đã đạt ở lần cuối | Case tải ảnh sai định dạng đã đạt ở lần cuối |
| L07 | TC_GH_07, 07B, 09, 13 | Trung bình tạm tính | Còn tồn tại, nguyên nhân chưa xác định | Báo cáo thấy website có kiểm tra tồn trong GioHangController nhưng chưa xác nhận tồn thực tế ngay trước thao tác; đề xuất kiểm tra tồn sản phẩm 27 |
| L08 | TC_KH_UI_01 | Thấp | Đã đạt ở lần cuối | Responsive được ghi nhận đã đạt ở lần cuối |
| L09 | TC_TK_01, 02, 03, 05 | Chưa đánh giá | Mới xuất hiện | Trước đó đạt; chưa xác định do giao diện đổi hay dữ liệu sản phẩm thay đổi |

Báo cáo ghi bảy testcase ban đầu đã đạt ở lần cuối: TC_AD_SP_04, TC_BM_01, TC_DH_02, TC_DH_03, TC_DH_08, TC_DH_26 và TC_KH_UI_01. Mười testcase ban đầu vẫn chưa đạt; thêm bốn testcase tìm kiếm mới không đạt ở lần cuối, tổng số không đạt/lỗi là 14.

### 5.5. Kiểm tra bảo mật cơ bản

| Mục | Kết quả được ghi trong báo cáo |
|---|---|
| Phân quyền | Ba testcase phân quyền và năm testcase bảo mật đạt ở lần cuối; TC_BM_01 được ghi nhận đã khắc phục |
| Mật khẩu website | Rà soát mã trong báo cáo ghi đăng ký và đặt lại mật khẩu lưu văn bản thường, không băm/không salt; đăng nhập so sánh trực tiếp, có nhánh tương thích Crypto.VerifyHashedPassword cho dữ liệu hash cũ. Báo cáo dẫn AccountController.cs dòng 57, 106 và 212; thuật toán/salt của hash cũ chưa xác định |
| Dữ liệu đầu vào | TC_BM_02 chặn chuỗi SQL injection trong ô tìm kiếm; kiểm tra số điện thoại và tỉnh/thành còn lỗi L04; tải ảnh sai định dạng đạt ở lần cuối |
| Khóa thanh toán | Báo cáo xác nhận dự án Katalon không chứa khóa MoMo/VNPay. Loại khóa của website được ghi là chưa xác định; báo cáo nêu Vnpay:HASH_SECRET được đặt qua AppSettings.Secrets.config và Web.config có tham chiếu tại dòng 17, 35 |
| Tài khoản test | Là dữ liệu giả lập; báo cáo ghi mật khẩu test còn viết trong WebHelpers và một số script, là hạn chế cần chuyển sang cấu hình riêng |

### 5.6. Hạn chế và đánh giá chung

- Dữ liệu đơn hàng tích lũy qua các lần chạy; kết quả phụ thuộc trạng thái dữ liệu và tồn kho đầu vào.
- Trong script được thống kê có 184 lần chờ tải trang, 66 delay cố định và chỉ 2 lần chờ phần tử; Smart Wait của Katalon đang tắt. Báo cáo xác định đây là nguy cơ chạy chậm và không ổn định khi máy tải nặng.
- resetStock đặt tồn qua giao diện admin; nếu trang quản trị sản phẩm lỗi, bước chuẩn bị dữ liệu cũng có thể lỗi theo.
- Bộ test chỉ được chạy trên một máy, một Chrome và cổng thanh toán sandbox; chưa đánh giá đa trình duyệt, thiết bị thật, tải hoặc CI/CD.
- Katalon ghi nhận hai gợi ý Self-healing; báo cáo lưu ý tính năng này có thể che một số lỗi locator.
- Lịch sử Git được cập nhật theo đợt, không tách commit theo từng lỗi; báo cáo dùng kết quả bốn lần chạy làm bằng chứng thay thế.
- Website và bộ Katalon không có AI chạy trong sản phẩm. Báo cáo dành Chương 6 cho việc nhóm sử dụng AI bên ngoài.

## 6. Gói testcase theo thành viên

Các thư mục dưới đây là gói testcase công khai theo người phụ trách. README trong từng gói liệt kê mã testcase và mô tả assertion tìm thấy trong script; những case chỉ smoke-check được ghi rõ theo nội dung script.

| Thành viên | GitHub | Gói và số testcase Katalon |
|---|---|---:|
| Nguyễn Huy Hoàng — 237480201013 | [yumereiuwu](https://github.com/yumereiuwu) | [Katalon/Hoang](Katalon/Hoang/README.md) — 49 |
| Nguyễn Thùy Dung — 237480201004 | [thyudunng](https://github.com/thyudunng) | [Katalon/Dung](Katalon/Dung/README.md) — 24 |
| Nguyễn Hà Anh — 237480201001 | [nguyenhaanh-dev](https://github.com/nguyenhaanh-dev) | [Katalon/HaAnh](Katalon/HaAnh/README.md) — 23 |
| Nguyễn Hồng Hà — 237480201009 | [NguyenHongHa22](https://github.com/NguyenHongHa22) | [Katalon/HongHa](Katalon/HongHa/README.md) — 23 |
| Lê Xuân Mạnh — 237480201043 | [LeManhnek](https://github.com/LeManhnek) | [Katalon/Manh](Katalon/Manh/README.md) — 25 |

Tổng số trong năm gói: 144 testcase Katalon. Ba testcase thủ công TC_AD_TK_01, TC_KH_TK_03 và TC_MM_03 được mô tả trong báo cáo nhưng không có script để chạy trong Katalon.