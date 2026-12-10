# Bộ testcase Katalon của Mạnh

Suite TS_Manh có 25 testcase đang bật chạy. Tài liệu dưới liệt kê từng mã và hành vi/assertion hiện có trong script.

GitHub: https://github.com/LeManhnek

## Danh sách testcase

| Mã testcase | Chức năng hoặc assertion trong script |
|---|---|
| TC_TK_01_TU_KHOA_TEN | Tìm theo tên “Hura”; kiểm tra query trên URL, sản phẩm Bánh Bông Lan Hura 25g và một kết quả. |
| TC_TK_02_TU_KHOA_DANH_MUC | Tìm theo từ “Snack”; kiểm tra URL, 9 kết quả và nội dung snack khoai tây. |
| TC_TK_03_CHU_HOA | Tìm với từ khóa viết hoa HURA; kiểm tra URL, một kết quả và sản phẩm Hura. |
| TC_TK_04_KHONG_TON_TAI | Tìm từ khóa không tồn tại; kiểm tra thông báo không có sản phẩm phù hợp và 0 kết quả. |
| TC_TK_05_RONG | Tìm từ khóa rỗng; kiểm tra danh sách có kết quả, không hiện trạng thái 0 kết quả. |
| TC_TK_06_KY_TU_DAC_BIET | Tìm ký tự đặc biệt; kiểm tra thông báo không có sản phẩm phù hợp, 0 kết quả và không có Server Error. |
| TC_TK_07_KHONG_DAU | Tìm từ khóa không dấu “banh”; script kỳ vọng 0 kết quả và thông báo không có sản phẩm phù hợp. |
| TC_KH_SP_01 | Mở route theo script trong nhóm khách hàng/sản phẩm; assertion hiện có chỉ kiểm tra không có Server Error. |
| TC_KH_SP_02 | Mở route theo script trong nhóm khách hàng/sản phẩm; assertion hiện có chỉ kiểm tra không có Server Error. |
| TC_KH_SP_03 | Mở route theo script trong nhóm khách hàng/sản phẩm; assertion hiện có chỉ kiểm tra không có Server Error. |
| TC_KH_SP_04 | Mở route theo script trong nhóm khách hàng/sản phẩm; assertion hiện có chỉ kiểm tra không có Server Error. |
| TC_KH_SP_05 | Mở route theo script trong nhóm khách hàng/sản phẩm; assertion hiện có chỉ kiểm tra không có Server Error. |
| TC_KH_SP_06 | Mở route theo script trong nhóm khách hàng/sản phẩm; assertion hiện có chỉ kiểm tra không có Server Error. |
| TC_KH_LH_01 | Mở trang liên hệ và kiểm tra có chữ “Liên hệ”; không thấy assertion gửi form trong script. |
| TC_KH_LH_02 | Mở trang liên hệ và kiểm tra có chữ “Liên hệ”; không thấy assertion gửi form trong script. |
| TC_KH_LH_03 | Mở trang liên hệ và kiểm tra có chữ “Liên hệ”; không thấy assertion gửi form trong script. |
| TC_KH_TT_01 | Mở route trong nhóm tài khoản; assertion hiện có chỉ kiểm tra không có Server Error. |
| TC_KH_TT_02 | Mở route trong nhóm tài khoản; assertion hiện có chỉ kiểm tra không có Server Error. |
| TC_KH_UI_01_MOBILE_RESPONSIVE | Kiểm tra không tràn ngang ở trang chủ và trang shop, đồng thời nút toggler hiển thị. |
| TC_AD_PN_01 | Đăng nhập admin, mở route nhóm AD_PN; assertion chỉ kiểm tra không có Server Error. |
| TC_AD_PN_02 | Đăng nhập admin, mở route nhóm AD_PN; assertion chỉ kiểm tra không có Server Error. |
| TC_AD_PN_03 | Đăng nhập admin, mở route nhóm AD_PN; assertion chỉ kiểm tra không có Server Error. |
| TC_AD_PQ_01_CHUA_DANG_NHAP | Truy cập route được bảo vệ khi chưa đăng nhập; kiểm tra URL chuyển về Account/Login. |
| TC_AD_PQ_02 | Truy cập route được bảo vệ bằng phiên người dùng thường; kiểm tra đích/URL là Account/Login. |
| TC_AD_PQ_03 | Truy cập route trong kịch bản đăng nhập admin; script kiểm tra URL cuối là Account/Login. |

## Thành phần gói

- 25 file testcase .tc và 25 script Groovy.
- 12 object được testcase/helper tham chiếu.
- Suite TS, WebHelpers, profile, listener, data và metadata Katalon được tham chiếu.
- Các script được lấy từ các file đã commit của project nguồn; không lấy thay đổi chưa commit của nhánh làm việc.
- Chưa chạy Katalon khi đóng gói.
