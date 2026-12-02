# PHÂN CÔNG KIỂM THỬ — DỰ ÁN `KiemThu_DoAnVat`

- **Tổng số Test Case**: 135 (Hà Anh: **71**, Hồng Hà: **64**)

| Người thực hiện | Module | Số TC | Danh sách ID TC | Thư mục Scripts liên quan |
|---|---|---:|---|---|
| Hà Anh | Admin - Danh mục | 3 | TC_AD_DM_01, TC_AD_DM_02, TC_AD_DM_03 | `Scripts/Admin` |
| Hà Anh | Admin - Liên hệ | 2 | TC_AD_LH_01, TC_AD_LH_02 | `Scripts/Admin` |
| Hà Anh | Admin - Người dùng | 4 | TC_AD_ND_01, TC_AD_ND_02, TC_AD_ND_03, TC_AD_ND_04 | `Scripts/Admin` |
| Hà Anh | Admin - Phiếu nhập | 3 | TC_AD_PN_01, TC_AD_PN_02, TC_AD_PN_03 | `Scripts/Admin` |
| Hà Anh | Admin - Phân quyền | 6 | TC_DN_02, TC_DN_04, TC_DN_08, TC_AD_PQ_01, TC_AD_PQ_02, TC_AD_PQ_03 | `Scripts/Admin` |
| Hà Anh | Admin - Sản phẩm | 13 | TC_AD_SP_01, TC_AD_SP_02, TC_AD_SP_03, TC_AD_SP_04, TC_AD_SP_05, TC_AD_SP_06, TC_AD_SP_07, TC_AD_SP_08, TC_AD_SP_09, TC_AD_SP_10, TC_AD_SP_11, TC_AD_SP_12, TC_AD_SP_13 | `Scripts/Admin` |
| Hà Anh | Admin - Thống kê | 1 | TC_AD_TK_01 | `Scripts/Admin` |
| Hà Anh | Admin - Đơn hàng | 10 | TC_AD_DH_01, TC_AD_DH_02, TC_AD_DH_03, TC_AD_DH_04, TC_AD_DH_05, TC_AD_DH_06, TC_AD_DH_07, TC_AD_DH_08, TC_AD_DH_09, TC_AD_DH_10 | `Scripts/Admin` |
| Hà Anh | Khách hàng - Sản phẩm | 6 | TC_KH_SP_01, TC_KH_SP_02, TC_KH_SP_03, TC_KH_SP_04, TC_KH_SP_05, TC_KH_SP_06 | `Scripts/Đặt hàng, Scripts/Khách hàng` |
| Hà Anh | Khách hàng - Tài khoản | 16 | TC_DN_01, TC_DN_03, TC_DN_05, TC_DN_06, TC_DN_07, TC_KH_DK_01, TC_KH_DK_02, TC_KH_DK_03, TC_KH_DK_04, TC_KH_DK_05, TC_KH_DK_06, TC_KH_DK_07, TC_KH_TK_01, TC_KH_TK_02, TC_KH_TK_03, TC_KH_TK_04 | `Scripts/Đăng nhập` |
| Hà Anh | Khách hàng - Tìm kiếm | 7 | TC_TK_01, TC_TK_02, TC_TK_03, TC_TK_04, TC_TK_05, TC_TK_06, TC_TK_07 | `Scripts/Tìm kiếm` |
| Hồng Hà | Bảo mật | 4 | TC_BM_01, TC_BM_02, TC_BM_03, TC_BM_04 | `Scripts/Bảo mật` |
| Hồng Hà | Khách hàng - Giỏ hàng | 18 | TC_GH_01, TC_GH_02, TC_GH_03, TC_GH_04, TC_GH_05, TC_GH_06, TC_GH_07, TC_GH_07B, TC_GH_08, TC_GH_09, TC_GH_10, TC_GH_11, TC_GH_12, TC_GH_13, TC_GH_14, TC_GH_15, TC_GH_16, TC_GH_17 | `Scripts/Giỏ Hàng` |
| Hồng Hà | Khách hàng - Liên hệ | 3 | TC_KH_LH_01, TC_KH_LH_02, TC_KH_LH_03 | `Scripts/Đặt hàng, Scripts/Khách hàng` |
| Hồng Hà | Khách hàng - MoMo | 5 | TC_DH_08, TC_MM_01, TC_MM_02, TC_MM_03, TC_MM_04 | `Scripts/Đặt hàng, Scripts/Khách hàng` |
| Hồng Hà | Khách hàng - Tin tức | 2 | TC_KH_TT_01, TC_KH_TT_02 | `Scripts/Đặt hàng, Scripts/Khách hàng` |
| Hồng Hà | Khách hàng - VNPay | 4 | TC_VNP_01, TC_VNP_02, TC_VNP_03, TC_VNP_04 | `Scripts/Đặt hàng, Scripts/Khách hàng` |
| Hồng Hà | Khách hàng - Đặt hàng | 25 | TC_DH_01, TC_DH_02, TC_DH_03, TC_DH_04, TC_DH_05, TC_DH_06, TC_DH_07, TC_DH_09, TC_DH_10, TC_DH_11, TC_DH_12, TC_DH_13, TC_DH_14, TC_DH_15, TC_DH_16, TC_DH_17, TC_DH_18, TC_DH_19, TC_DH_20, TC_DH_21, TC_DH_22, TC_DH_23, TC_DH_24, TC_DH_25, TC_DH_26 | `Scripts/Đặt hàng, Scripts/Khách hàng` |
| Hồng Hà | Tồn kho | 2 | TC_TON_01, TC_TON_02 | `Scripts/Đặt hàng, Scripts/Khách hàng` |
| Hồng Hà | UI / Responsive | 1 | TC_BM_05 | `Scripts/Bảo mật` |

## File dùng chung (chỉ một người sửa mỗi lần, pull trước khi sửa)
- `Keywords/vn/doanvat/WebHelpers.groovy`
- `Test Suites/*` (`TS_Smoke.ts`, `TS_Regression.ts`, `TSC_All.ts`, ...)
- `Profiles/default.glbl`
- `Object Repository/*` (các object dùng chung)
- `BaoCao_TestCase_v4.xlsx` (file tổng hợp chung)
