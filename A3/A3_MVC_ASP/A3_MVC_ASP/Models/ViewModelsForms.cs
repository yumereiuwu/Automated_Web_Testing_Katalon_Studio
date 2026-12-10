using System.ComponentModel.DataAnnotations;

namespace A3_MVC_ASP.Models
{
    public class LoginVm
    {
        [Required(ErrorMessage = "Vui lòng nhập email")]
        [EmailAddress(ErrorMessage = "Email không đúng định dạng")]
        public string Email { get; set; }

        [Required(ErrorMessage = "Vui lòng nhập mật khẩu")]
        [DataType(DataType.Password)]
        public string MatKhau { get; set; }

        public string ReturnUrl { get; set; }
    }

    public class RegisterVm
    {
        [Required(ErrorMessage = "Vui lòng nhập họ tên")]
        [StringLength(100, ErrorMessage = "Họ tên không được vượt quá 100 ký tự")]
        public string HoTen { get; set; }

        [Required(ErrorMessage = "Vui lòng nhập email")]
        [EmailAddress(ErrorMessage = "Email không đúng định dạng")]
        [StringLength(150, ErrorMessage = "Email không được vượt quá 150 ký tự")]
        public string Email { get; set; }

        [Required(ErrorMessage = "Vui lòng nhập mật khẩu")]
        [StringLength(100, MinimumLength = 4, ErrorMessage = "Mật khẩu phải từ 4 đến 100 ký tự")]
        [DataType(DataType.Password)]
        public string MatKhau { get; set; }

        [DataType(DataType.Password)]
        [Compare("MatKhau", ErrorMessage = "Mật khẩu xác nhận không khớp")]
        public string MatKhauXacNhan { get; set; }

        [StringLength(15, ErrorMessage = "Số điện thoại không được vượt quá 15 ký tự")]
        public string SoDienThoai { get; set; }

        [StringLength(255, ErrorMessage = "Địa chỉ không được vượt quá 255 ký tự")]
        public string DiaChi { get; set; }
    }

    public class ForgotPasswordVm
    {
        [Required(ErrorMessage = "Vui lòng nhập email")]
        [EmailAddress(ErrorMessage = "Email không đúng định dạng")]
        public string Email { get; set; }

        [StringLength(100, MinimumLength = 4, ErrorMessage = "Mật khẩu mới tối thiểu 4 ký tự")]
        [DataType(DataType.Password)]
        public string MatKhauMoi { get; set; }

        [DataType(DataType.Password)]
        [Compare("MatKhauMoi", ErrorMessage = "Mật khẩu xác nhận không khớp")]
        public string XacNhanMatKhauMoi { get; set; }

        public string Otp { get; set; }
        public bool IsOtpStep { get; set; }
    }

    public class DatHangVm
    {
        [StringLength(100, ErrorMessage = "Họ tên không được vượt quá 100 ký tự")]
        public string TenKhachHang { get; set; }

        [StringLength(15, ErrorMessage = "Số điện thoại không được vượt quá 15 ký tự")]
        public string SoDienThoai { get; set; }

        [Required(ErrorMessage = "Vui lòng nhập địa chỉ giao hàng")]
        [StringLength(255, ErrorMessage = "Địa chỉ giao hàng không được vượt quá 255 ký tự")]
        public string DiaChiGiao { get; set; }

        [Required(ErrorMessage = "Vui lòng chọn tỉnh/thành nhận hàng")]
        [StringLength(100, ErrorMessage = "Tỉnh/thành không được vượt quá 100 ký tự")]
        public string TinhThanh { get; set; }

        public decimal PhiVanChuyen { get; set; }

        [Required(ErrorMessage = "Vui lòng chọn hình thức thanh toán")]
        public string HinhThucThanhToan { get; set; }

        [StringLength(500, ErrorMessage = "Ghi chú không được vượt quá 500 ký tự")]
        public string GhiChu { get; set; }
    }

    public class LienHeGuiVm
    {
        [Required(ErrorMessage = "Vui lòng nhập họ tên")]
        [StringLength(100, ErrorMessage = "Họ tên không được vượt quá 100 ký tự")]
        public string HoTen { get; set; }

        [Required(ErrorMessage = "Vui lòng nhập email")]
        [EmailAddress(ErrorMessage = "Email không đúng định dạng")]
        [StringLength(150, ErrorMessage = "Email không được vượt quá 150 ký tự")]
        public string Email { get; set; }

        [StringLength(15, ErrorMessage = "Số điện thoại không được vượt quá 15 ký tự")]
        public string SoDienThoai { get; set; }

        [StringLength(200, ErrorMessage = "Tiêu đề không được vượt quá 200 ký tự")]
        public string TieuDe { get; set; }

        [Required(ErrorMessage = "Vui lòng nhập nội dung")]
        [StringLength(2000, ErrorMessage = "Nội dung không được vượt quá 2000 ký tự")]
        public string NoiDung { get; set; }
    }

    public class SanPhamFormVm
    {
        public int? MaSanPham { get; set; }

        [Required(ErrorMessage = "Vui lòng nhập tên sản phẩm")]
        [StringLength(150, ErrorMessage = "Tên sản phẩm không được vượt quá 150 ký tự")]
        public string TenSanPham { get; set; }

        [Required(ErrorMessage = "Vui lòng chọn danh mục")]
        public int MaDanhMuc { get; set; }

        public int? MaNhaCungCap { get; set; }

        [StringLength(1000, ErrorMessage = "Mô tả không được vượt quá 1000 ký tự")]
        public string MoTa { get; set; }

        public decimal GiaNhap { get; set; }

        [Range(0, double.MaxValue, ErrorMessage = "Giá bán không được âm")]
        public decimal GiaBan { get; set; }

        [Range(0, 100, ErrorMessage = "Phần trăm giảm phải từ 0 đến 100")]
        public decimal PhanTramGiam { get; set; }

        [Range(0, int.MaxValue, ErrorMessage = "Số lượng tồn không được âm")]
        public int SoLuongTon { get; set; }

        [StringLength(30, ErrorMessage = "Đơn vị tính không được vượt quá 30 ký tự")]
        public string DonViTinh { get; set; }

        [StringLength(255, ErrorMessage = "Tên file ảnh không được vượt quá 255 ký tự")]
        public string HinhAnh { get; set; }

        public bool ConHoatDong { get; set; }
    }

    public class PhieuNhapTaoVm
    {
        [Required(ErrorMessage = "Vui lòng nhập mã phiếu")]
        [StringLength(20, ErrorMessage = "Mã phiếu không được vượt quá 20 ký tự")]
        public string MaPhieu { get; set; }

        public int? MaNhaCungCap { get; set; }

        [StringLength(500, ErrorMessage = "Ghi chú không được vượt quá 500 ký tự")]
        public string GhiChu { get; set; }

        [Required(ErrorMessage = "Vui lòng chọn sản phẩm")]
        public int MaSanPham { get; set; }

        [Range(1, int.MaxValue, ErrorMessage = "Số lượng nhập phải lớn hơn 0")]
        public int SoLuong { get; set; }

        public decimal DonGiaNhap { get; set; }
    }
}
