# PHÂN CÔNG KIỂM THỬ — DỰ ÁN `KiemThu_DoAnVat`

- **Tổng số Test Case thiết kế:** **147** (`144` trong Katalon + `3` thủ công)
- **Phân công 5 thành viên:** Hoàng (**50**), Dung (**25**), Mạnh (**25**), Hà Anh (**24**), Hồng Hà (**23**)

| Thành viên | Độ khó / Tải | Phụ trách thư mục / module | Số TC Katalon | TC thủ công | Tổng TC | Test Suite riêng |
|---|---|---|---:|---|---:|---|
| **Hoàng** | **Khó & Nhiều nhất** | `Đặt hàng/Đơn hàng COD` (`28`), `Đặt hàng/VNPay` (`9`), `Đặt hàng/MoMo` (`5`), `Đặt hàng/Tồn kho` (`2`), `Bảo mật` (`5`) | **49** | `TC_MM_03` (`1`) | **50** | `Test Suites/PhanCong/TS_Hoang.ts` |
| **Dung** | **Dễ** | `Đăng nhập/Đăng nhập` (`9`), `Đăng nhập/Đăng ký` (`7`), `Đăng nhập/Tài khoản` (`3`), `Admin/Danh mục` (`3`), `Admin/Liên hệ` (`2`) | **24** | `TC_KH_TK_03` (`1`) | **25** | `Test Suites/PhanCong/TS_Dung.ts` |
| **Mạnh** | **Dễ** | `Tìm kiếm` (`7`), `Khách hàng/Sản phẩm` (`6`), `Khách hàng/Liên hệ` (`3`), `Khách hàng/Tin tức` (`2`), `Khách hàng/Giao diện` (`1`), `Admin/Phiếu nhập` (`3`), `Admin/Phân quyền` (`3`) | **25** | *(không)* | **25** | `Test Suites/PhanCong/TS_Manh.ts` |
| **Hà Anh** | **Trung bình** | `Giỏ Hàng` (`19`), `Admin/Người dùng` (`4`) | **23** | `TC_AD_TK_01` (`1`) | **24** | `Test Suites/PhanCong/TS_HaAnh.ts` |
| **Hồng Hà** | **Trung bình** | `Admin/Đơn hàng` (`10`), `Admin/Sản phẩm` (`13`) | **23** | *(không)* | **23** | `Test Suites/PhanCong/TS_HongHa.ts` |
| **Tổng cộng** | | **Toàn bộ dự án** | **144** | **3** | **147** | |

## File dùng chung (chỉ một người sửa mỗi lần, pull trước khi sửa)
- `Keywords/vn/doanvat/WebHelpers.groovy`
- `Test Suites/*` (`TS_Smoke.ts`, `TS_Regression.ts`, `TSC_All.ts`, ...)
- `Profiles/default.glbl`
- `Object Repository/*` (các object dùng chung)
- `BaoCao_TestCase_v5.xlsx` (file tổng hợp chung)
