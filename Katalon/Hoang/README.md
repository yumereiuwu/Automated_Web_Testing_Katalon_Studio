# Bộ testcase Katalon của Hoàng

Gói này chứa suite TS_Hoang lấy từ project Katalon hiện tại, gồm 49 testcase đang bật chạy. Phân nhóm theo tiền tố mã testcase:

- TC_BM: 5 testcase
- TC_DH: 28 testcase
- TC_MM: 5 testcase
- TC_TON: 2 testcase
- TC_VNP: 9 testcase

## Thành phần

- 49 file testcase .tc và 49 script Groovy tương ứng.
- 27 object trong Object Repository được testcase/helper tham chiếu.
- Keyword dùng chung WebHelpers, data BoundaryData, profile mặc định và test listener liên quan.
- Suite: Test Suites/PhanCong/TS_Hoang.ts.

## Cách sử dụng

Đây là gói project Katalon được tách theo suite. Có thể mở thư mục này trong Katalon. Nếu nhập vào project Katalon đang dùng, sao chép nội dung các thư mục Test Cases, Scripts, Object Repository, Keywords, Data Files, Profiles, Test Listeners, Test Suites và settings vào thư mục gốc project, giữ nguyên đường dẫn tương đối. Kiểm tra profile default và đảm bảo website local đang chạy trước khi tự chạy suite.

Nội dung được lấy từ các file đã commit của project nguồn; chưa chạy Katalon trong lúc đóng gói.
