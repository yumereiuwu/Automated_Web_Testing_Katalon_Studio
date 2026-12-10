# Bộ testcase Katalon của Dung

Suite TS_Dung có 24 testcase đang bật chạy: 9 TC_DN, 10 TC_KH và 5 TC_AD. Nội dung dưới mô tả assertion và hành động có trong script Groovy; tên nhóm không được xem là bằng chứng rằng script đã thực hiện CRUD nếu script không có thao tác đó.

## Đăng nhập và đăng xuất — TC_DN

| Testcase | Chức năng/assertion trong script |
|---|---|
| TC_DN_01_USER | Đăng nhập khách hàng; kiểm tra URL quay về trang chủ. |
| TC_DN_02_ADMIN | Đăng nhập admin; kiểm tra URL chuyển đến khu vực /Admin. |
| TC_DN_03_USER_SAI_MK | Đăng nhập khách hàng với mật khẩu sai; kiểm tra thông báo email hoặc mật khẩu không đúng. |
| TC_DN_04_ADMIN_SAI_MK | Đăng nhập admin với mật khẩu sai; kiểm tra cùng thông báo không đúng. |
| TC_DN_05_TRONG_EMAIL | Để trống email; kiểm tra thông báo yêu cầu nhập email. |
| TC_DN_06_TRONG_MK | Để trống mật khẩu; kiểm tra thông báo yêu cầu nhập mật khẩu. |
| TC_DN_07__EMAIL_CHUA_DK | Dùng email chưa đăng ký; kiểm tra thông báo email hoặc mật khẩu không đúng. |
| TC_DN_08_USER_VAO_ADMIN | Đăng nhập người dùng thường, mở /Admin; kiểm tra bị chuyển về /Account/Login. |
| TC_DN_09_DANG_XUAT | Đăng xuất khách hàng; kiểm tra trang chủ hiển thị liên kết ĐĂNG NHẬP. |

## Đăng ký và tài khoản khách hàng — TC_KH

| Testcase | Hành vi được script kiểm tra |
|---|---|
| TC_KH_DK_01 | Mở /Account/Register và kiểm tra có chữ “Đăng ký”. Script không nhập/gửi biểu mẫu trong mã hiện tại. |
| TC_KH_DK_02 | Mở /Account/Register và kiểm tra có chữ “Đăng ký”. Script không nhập/gửi biểu mẫu trong mã hiện tại. |
| TC_KH_DK_03 | Mở /Account/Register và kiểm tra có chữ “Đăng ký”. Script không nhập/gửi biểu mẫu trong mã hiện tại. |
| TC_KH_DK_04 | Mở /Account/Register và kiểm tra có chữ “Đăng ký”. Script không nhập/gửi biểu mẫu trong mã hiện tại. |
| TC_KH_DK_05 | Mở /Account/Register và kiểm tra có chữ “Đăng ký”. Script không nhập/gửi biểu mẫu trong mã hiện tại. |
| TC_KH_DK_06 | Mở /Account/Register và kiểm tra có chữ “Đăng ký”. Script không nhập/gửi biểu mẫu trong mã hiện tại. |
| TC_KH_DK_07 | Mở /Account/Register và kiểm tra có chữ “Đăng ký”. Script không nhập/gửi biểu mẫu trong mã hiện tại. |
| TC_KH_TK_01 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”; không thấy assertion cụ thể về tài khoản trong script. |
| TC_KH_TK_02 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”; không thấy assertion cụ thể về tài khoản trong script. |
| TC_KH_TK_04 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”; không thấy assertion cụ thể về tài khoản trong script. |

## Khu vực admin — TC_AD

| Testcase | Hành vi được script kiểm tra |
|---|---|
| TC_AD_DM_01 | Đăng nhập admin, mở /Admin và kiểm tra không xuất hiện “Server Error”. |
| TC_AD_DM_02 | Đăng nhập admin, mở /Admin và kiểm tra không xuất hiện “Server Error”. |
| TC_AD_DM_03 | Đăng nhập admin, mở /Admin và kiểm tra không xuất hiện “Server Error”. |
| TC_AD_LH_01 | Đăng nhập admin, mở /Admin và kiểm tra không xuất hiện “Server Error”. |
| TC_AD_LH_02 | Đăng nhập admin, mở /Admin và kiểm tra không xuất hiện “Server Error”. |

Các mã DM/LH phân nhóm theo tên testcase, nhưng script hiện tại chỉ kiểm tra trang admin tải không có Server Error; chưa thấy thao tác/assertion tạo, sửa hoặc xóa danh mục/liên hệ.

## Thành phần đi kèm

Gói gồm suite TS_Dung, 24 file .tc, 24 script Groovy, Object Repository objects được tham chiếu, WebHelpers và metadata/profile/listener Katalon cần thiết. Các file được lấy từ commit đã có của project Katalon; chưa chạy suite.
