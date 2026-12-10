# Bộ testcase Katalon của Hồng Hà

Suite TS_HongHa có 23 testcase đang bật chạy. Tài liệu dưới liệt kê từng mã và hành vi/assertion hiện có trong script.

GitHub: https://github.com/NguyenHongHa22

## Danh sách testcase

| Mã testcase | Chức năng hoặc assertion trong script |
|---|---|
| TC_AD_DH_01 | Đăng nhập admin, mở trang đơn hàng; script chỉ kiểm tra không có Server Error. |
| TC_AD_DH_02_CHUYEN_TRANG_THAI | Thực hiện kịch bản chuyển trạng thái đơn; kiểm tra thông báo “Đã xác nhận”. |
| TC_AD_DH_03_HUY_DON_HOAN_KHO | Hủy đơn theo kịch bản và kiểm tra thông báo “Đã hủy”; script dùng resetStock. |
| TC_AD_DH_04 | Mở trang thuộc nhóm admin đơn hàng; script chỉ kiểm tra không có Server Error. |
| TC_AD_DH_05 | Mở trang đơn hàng và kiểm tra có tiêu đề/nội dung “Đơn hàng”. |
| TC_AD_DH_06 | Mở trang thuộc nhóm admin đơn hàng; script chỉ kiểm tra không có Server Error. |
| TC_AD_DH_07 | Mở trang thuộc nhóm admin đơn hàng; script chỉ kiểm tra không có Server Error. |
| TC_AD_DH_08 | Mở trang thuộc nhóm admin đơn hàng; script chỉ kiểm tra không có Server Error. |
| TC_AD_DH_09 | Mở trang thuộc nhóm admin đơn hàng; script chỉ kiểm tra không có Server Error. |
| TC_AD_DH_10 | Mở trang thuộc nhóm admin đơn hàng; script chỉ kiểm tra không có Server Error. |
| TC_AD_SP_01 | Thêm sản phẩm qua admin; kiểm tra thông báo “Đã thêm sản phẩm”. |
| TC_AD_SP_02 | Mở trang quản lý sản phẩm; script chỉ kiểm tra không có Server Error. |
| TC_AD_SP_03 | Mở trang quản lý sản phẩm; script chỉ kiểm tra không có Server Error. |
| TC_AD_SP_04 | Gửi ảnh có phần mở rộng không được phép; kiểm tra thông báo chỉ cho phép .jpg, .jpeg, .png, .gif, .webp. |
| TC_AD_SP_05 | Mở trang quản lý sản phẩm; script chỉ kiểm tra không có Server Error. |
| TC_AD_SP_06 | Mở trang quản lý sản phẩm; script chỉ kiểm tra không có Server Error. |
| TC_AD_SP_07 | Mở trang quản lý sản phẩm; script chỉ kiểm tra không có Server Error. |
| TC_AD_SP_08 | Thử giá bán -1000; kiểm tra giá thực tế khác -1000, không có Server Error và không có thông báo thêm thành công. |
| TC_AD_SP_09 | Mở trang quản lý sản phẩm sau thao tác nhập liệu; assertion hiện có chỉ kiểm tra không có Server Error. |
| TC_AD_SP_10 | Mở trang quản lý sản phẩm; script chỉ kiểm tra không có Server Error. |
| TC_AD_SP_11 | Mở trang thuộc nhóm quản lý sản phẩm; script chỉ kiểm tra không có Server Error. |
| TC_AD_SP_12 | Mở trang quản lý sản phẩm; script chỉ kiểm tra không có Server Error. |
| TC_AD_SP_13 | Mở trang quản lý sản phẩm; script chỉ kiểm tra không có Server Error. |

## Thành phần gói

- 23 file testcase .tc và 23 script Groovy.
- 11 object được testcase/helper tham chiếu.
- Suite TS, WebHelpers, profile, listener, data và metadata Katalon được tham chiếu.
- Các script được lấy từ các file đã commit của project nguồn; không lấy thay đổi chưa commit của nhánh làm việc.
- Chưa chạy Katalon khi đóng gói.
