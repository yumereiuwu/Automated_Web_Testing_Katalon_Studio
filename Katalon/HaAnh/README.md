# Bộ testcase Katalon của Hà Anh

Suite TS_HaAnh có 23 testcase đang bật chạy. Tài liệu dưới liệt kê từng mã và hành vi/assertion hiện có trong script.

GitHub: https://github.com/nguyenhaanh-dev

## Danh sách testcase

| Mã testcase | Chức năng hoặc assertion trong script |
|---|---|
| TC_GH_01_THEM_SP | Thêm Bánh cosy (id=27) từ trang chi tiết; kiểm tra thông báo thêm giỏ thành công. |
| TC_GH_02_SP_GIAM_GIA | Thêm Bánh danisa 908g vào giỏ và kiểm tra testcase sản phẩm giảm giá (có assertion giá 270.000 trong script). |
| TC_GH_03_DOI_SO_LUONG | Đổi số lượng sản phẩm giảm giá trong giỏ; kiểm tra giỏ và giá 270.000 theo assertion. |
| TC_GH_04_SO_LUONG_BANG_0 | Đặt số lượng bằng 0 rồi cập nhật; script kỳ vọng ô số lượng là 1. |
| TC_GH_05_CAP_NHAT_VUOT_TON | Cập nhật số lượng lên 999; script kỳ vọng ô số lượng là 30. |
| TC_GH_06_XOA_SP | Xóa sản phẩm khỏi giỏ; kiểm tra giỏ trống. |
| TC_GH_07B_THEM_VUOT_TON_SERVER | Gọi trực tiếp endpoint thêm giỏ với id=27, sl=5; kiểm tra quay về chi tiết, báo không đủ hàng và tồn hiển thị 4. |
| TC_GH_07_THEM_VUOT_TON | Thêm số lượng 5 của sản phẩm id=27 vượt tồn; kiểm tra thông báo không đủ hàng và vẫn ở trang chi tiết. |
| TC_GH_08_TONG_TIEN_NHIEU_SAN_PHAM | Thêm hai sản phẩm id=24 và id=27; kiểm tra tổng tiền 75.000. |
| TC_GH_09_THEM_TRUNG_VUOT_TON | Thêm lặp sản phẩm làm tổng lượng trong giỏ vượt tồn; kiểm tra thông báo số lượng trong giỏ vượt tồn kho. |
| TC_GH_10 | Mở trang chủ và chỉ kiểm tra không xuất hiện Server Error. |
| TC_GH_11 | Kiểm tra giỏ có số lượng 3 và tổng tiền 120.000. |
| TC_GH_12 | Chuẩn bị tồn kho, kiểm tra số lượng 4 và tổng tiền 160.000. |
| TC_GH_13 | Đặt số lượng 5 trong giỏ; script kỳ vọng ô số lượng là 4. |
| TC_GH_14 | Kiểm tra giá trị số lượng trong giỏ là 1. |
| TC_GH_15 | Kiểm tra giá trị số lượng trong giỏ là 1. |
| TC_GH_16 | Nhập số lượng âm -5; script kỳ vọng giá trị ô số lượng là 1. |
| TC_GH_17 | Truy cập sản phẩm không tìm thấy; kiểm tra trang sản phẩm và thông báo không tìm thấy. |
| TC_GH_18_THEM_DUNG_SO_LUONG_UI | Thêm đúng số lượng qua giao diện cho sản phẩm id=24; kiểm tra thông báo thành công và badge giỏ là 3. |
| TC_AD_ND_01 | Đăng nhập admin, mở trang thuộc nhóm AD_ND và kiểm tra dữ liệu khách thử nghiệm hiển thị. |
| TC_AD_ND_02 | Mở trang thuộc nhóm AD_ND sau đăng nhập admin; script chỉ kiểm tra không có Server Error. |
| TC_AD_ND_03 | Mở trang thuộc nhóm AD_ND sau đăng nhập admin; script chỉ kiểm tra không có Server Error. |
| TC_AD_ND_04 | Mở trang thuộc nhóm AD_ND sau đăng nhập admin; script chỉ kiểm tra không có Server Error. |

## Thành phần gói

- 23 file testcase .tc và 23 script Groovy.
- 21 object được testcase/helper tham chiếu.
- Suite TS, WebHelpers, profile, listener, data và metadata Katalon được tham chiếu.
- Các script được lấy từ các file đã commit của project nguồn; không lấy thay đổi chưa commit của nhánh làm việc.
- Chưa chạy Katalon khi đóng gói.
