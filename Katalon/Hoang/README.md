# Bộ testcase Katalon của Hoàng

Suite TS_Hoang có 49 testcase được bật chạy: 28 TC_DH, 5 TC_MM, 9 TC_VNP, 2 TC_TON và 5 TC_BM. Bảng dưới ghi mục tiêu theo tên testcase, thao tác và assertion đang có trong script Groovy.

## Đặt hàng và COD — TC_DH

| Testcase | Chức năng/assertion trong script |
|---|---|
| TC_DH_01_TIEN_MAT_SUCESS | Đi qua luồng đặt hàng COD; kiểm tra URL giỏ hàng/trang đặt hàng và phí vận chuyển 15.000. |
| TC_DH_02_TRONG_DIA_CHI | Bỏ trống địa chỉ giao hàng; phải ở lại trang đặt hàng, hiện thông báo yêu cầu địa chỉ và không hiện thành công. |
| TC_DH_03_KHONG_CHON_TINH_THANH | Không chọn tỉnh/thành; phải ở lại trang đặt hàng và hiện thông báo chọn tỉnh/thành. |
| TC_DH_04_PHI_SHIP_HA_NOI_15K | Chọn Hà Nội và kiểm tra phí vận chuyển 15.000. |
| TC_DH_05_PHI_SHIP_HCM_20K | Chọn TP. Hồ Chí Minh và kiểm tra phí vận chuyển 20.000. |
| TC_DH_06_GIO_TRONG_VAO_DAT_HANG | Truy cập đặt hàng khi giỏ trống; kiểm tra bị đưa về giỏ và có thông báo giỏ trống. |
| TC_DH_07_GHI_CHU_QUA_500_KY_TU | Nhập ghi chú 501 ký tự; kiểm tra không hoàn tất đặt hàng và nội dung phản hồi có giới hạn 500. |
| TC_DH_08 (MoMo) | Chọn MoMo, mở cổng sandbox, quay về bằng nút của cổng; script kỳ vọng trang hoàn tất và thông báo MoMo thành công. |
| TC_DH_09 | Dùng số điện thoại không hợp lệ “abc”; kiểm tra không đi tới URL HoanTat. |
| TC_DH_10 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”. |
| TC_DH_12 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”. |
| TC_DH_13 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”. |
| TC_DH_14 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”. |
| TC_DH_15 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”. |
| TC_DH_16 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”. |
| TC_DH_17 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”. |
| TC_DH_18 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”. |
| TC_DH_25 | Mở trang chủ và kiểm tra không xuất hiện “Server Error”. |
| TC_DH_11 | Lấy field, length và expectedMsg từ Data Files/BoundaryData; nhập dữ liệu biên, đặt hàng và kiểm tra trang HoanTat cùng thông báo mong đợi từ dữ liệu. |
| TC_DH_19 | Kiểm tra phí vận chuyển là 15.000. |
| TC_DH_20 | Kiểm tra phí vận chuyển là 20.000. |
| TC_DH_21 | Đặt COD sản phẩm id=27 tại Hà Nội; kiểm tra hoàn tất và tổng tiền hiển thị 55.000. |
| TC_DH_22 | Đặt COD sản phẩm id=27 từ giỏ; kiểm tra tổng tiền hiển thị 55.000. |
| TC_DH_23 | Bỏ trống tỉnh/thành giao hàng; kiểm tra không tới HoanTat. |
| TC_DH_24 | Sau khi tạo đơn COD, mở lại giỏ và kiểm tra giỏ trống. |
| TC_DH_26 | Đặt hàng với tồn kho thấp hơn số lượng cần; kiểm tra thông báo không đủ tồn kho. Script gọi resetStock để chuẩn bị và dọn dữ liệu. |
| TC_DH_27_MUA_NGAY_CHUYEN_THANG_THANH_TOAN | Mua ngay với số lượng 2; kiểm tra chuyển thẳng đến trang đặt hàng và số lượng 2. |
| TC_DH_28_MUA_NGAY_VUOT_TON | Mua ngay vượt tồn kho sản phẩm id=27; kiểm tra còn ở trang chi tiết và hiện thông báo không đủ hàng. |

## Thanh toán MoMo — TC_MM

| Testcase | Chức năng/assertion trong script |
|---|---|
| TC_MM_01 | Tạo đơn COD rồi gọi trực tiếp /Payment/MomoReturn; kiểm tra không có thông báo MoMo thành công và đơn không mang trạng thái đã thanh toán. |
| TC_MM_02 | Tên/comment nói về IPN sai chữ ký, nhưng script hiện tại chỉ mở trang chủ và kiểm tra không có Server Error; không thấy lệnh gửi POST tới /Payment/MomoIpn. IPN chưa được thực thi bởi script này. |
| TC_MM_04 | Tạo giao dịch MoMo và kiểm tra phần tử quay về của cổng thanh toán xuất hiện. |
| TC_MM_05_MOMO_MUA_NGAY | Mua ngay, chọn MoMo và kiểm tra đã chuyển tới cổng sandbox. |
| TC_MM_06_MOMO_TAO_LAI_THANH_TOAN | Tạo đơn MoMo chưa thanh toán; nếu nút tạo lại thanh toán hiện diện thì bấm và kiểm tra cổng MoMo. |

## Thanh toán VNPay — TC_VNP

| Testcase | Chức năng/assertion trong script |
|---|---|
| TC_VNP_01_HUY_THANH_TOAN | Bắt đầu thanh toán VNPay và kiểm tra URL thuộc sandbox; tên testcase là hủy giao dịch, assertion nhìn thấy trong script là đã tới sandbox. |
| TC_VNP_02_GIA_MAO_CHU_KY | Gọi Return không có chữ ký; kiểm tra không hiện thành công và không hiển thị trạng thái đã thanh toán. |
| TC_VNP_03 | Script đi vào luồng VNPay và kiểm tra URL sandbox. Mã testcase không có mô tả thêm trong file hiện tại. |
| TC_VNP_04 | Gọi Return với vnp_SecureHash=SAI_CHU_KY; kiểm tra không hiện thành công và không hiển thị trạng thái đã thanh toán. |
| TC_VNP_05_THANH_CONG_NCB | Thanh toán qua thẻ NCB sandbox; kiểm tra trang HoanTat và thông báo thanh toán thành công. |
| TC_VNP_06_THE_KHONG_DU_SO_DU | Thẻ NCB sandbox không đủ số dư; kiểm tra không hiện thông báo thanh toán thành công. |
| TC_VNP_07_THE_CHUA_KICH_HOAT | Thẻ NCB sandbox chưa kích hoạt; kiểm tra không hiện thông báo thanh toán thành công. |
| TC_VNP_08_THE_BI_KHOA | Thẻ NCB sandbox bị khóa; kiểm tra không hiện thông báo thanh toán thành công. |
| TC_VNP_09_THE_HET_HAN | Thẻ NCB sandbox hết hạn; kiểm tra không hiện thông báo thanh toán thành công. |

## Tồn kho — TC_TON

| Testcase | Chức năng/assertion trong script |
|---|---|
| TC_TON_01 | Đặt 2 sản phẩm id=27 sau khi chuẩn bị tồn kho 4; kiểm tra trang chi tiết hiển thị tồn kho 2, sau đó gọi resetStock. |
| TC_TON_02 | Chuẩn bị tồn kho 4, tạo đơn, đăng nhập admin, chọn trạng thái lọc DaHuy rồi mở chi tiết sản phẩm; kiểm tra trang có text “4”. |

## Bảo mật và giao diện — TC_BM

| Testcase | Chức năng/assertion trong script |
|---|---|
| TC_BM_01_IDOR_HOAN_TAT | Truy cập URL HoanTat với mã đơn cố định; kiểm tra không hiện “Mã đơn:”. |
| TC_BM_02_SQLI_TIM_KIEM | Tìm kiếm với dữ liệu kiểm thử SQL injection; kiểm tra thông báo không có sản phẩm phù hợp và không có Server Error. |
| TC_BM_03_XSS_GHI_CHU | Gửi payload XSS trong ghi chú; kiểm tra không bật alert và chuỗi script không xuất hiện trong HTML. |
| TC_BM_04_CSRF_GIO_HANG | Gửi yêu cầu thêm giỏ theo kịch bản CSRF; kiểm tra response không phải mã 200. |
| TC_BM_05 | Mở URL bằng baseUrl + p; kiểm tra scrollWidth <= clientWidth + 2. Biến p không được khai báo trong chính script. |

## Ghi chú cấu trúc

- Suite chứa 49 liên kết đang bật chạy; TC_MM_03 không nằm trong TS_Hoang.ts nên không có trong gói tự động này.
- Các testcase mang tên chung như TC_DH_10 hoặc TC_VNP_03 được mô tả theo assertion thực có trong Groovy; không suy diễn mục tiêu ngoài mã.
- Gói được lấy từ các file đã commit của project nguồn. Chưa chạy Katalon trong lúc cập nhật tài liệu.
