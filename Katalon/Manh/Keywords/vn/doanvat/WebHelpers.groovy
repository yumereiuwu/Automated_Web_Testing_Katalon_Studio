package vn.doanvat

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

public class WebHelpers {

	@Keyword
	def openAndGo(String path) {
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		String p = path ?: ''
		if (!p.startsWith('/')) { p = '/' + p }
		WebUI.navigateToUrl(GlobalVariable.baseUrl + p)
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def login(String email, String pass) {
		WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Account/Login')
		WebUI.waitForPageLoad(10)
		WebUI.setText(findTestObject('Page_ng nhp  n vt ngon/input_email'), email)
		WebUI.setText(findTestObject('Page_ng nhp  n vt ngon/input_loginPassword'), pass)
		WebUI.click(findTestObject('Page_ng nhp  n vt ngon/button_ng nhp'))
		for (int i = 0; i < 20; i++) {
			String cur = WebUI.getUrl()
			if (cur != null && !cur.contains('/Account/Login')) { break }
			WebUI.delay(0.5)
		}
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def loginAdmin() {
		login('admin@doanvat.vn', 'Admin123')
		for (int i = 0; i < 20; i++) {
			String cur = WebUI.getUrl()
			if (cur != null && cur.contains('/Admin')) { break }
			WebUI.delay(0.5)
		}
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def addToCart(int id, int sl = 1) {
		WebUI.navigateToUrl("${GlobalVariable.baseUrl}/GioHang/Them?id=${id}&sl=${sl}")
		for (int i = 0; i < 20; i++) {
			String cur = WebUI.getUrl()
			if (cur != null && !cur.contains('/GioHang/Them')) { break }
			WebUI.delay(0.5)
		}
		WebUI.waitForPageLoad(10)
		WebUI.navigateToUrl("${GlobalVariable.baseUrl}/GioHang")
		WebUI.waitForPageLoad(10)
		WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)
	}

	@Keyword
	def fillShipping(String ten, String sdt, String diaChi, String tinhThanh, String hinhThuc = 'TienMat', String ghiChu = '') {
		WebUI.setText(findTestObject('Page_t hng  n vt ngon/input_TenKhachHang'), ten)
		WebUI.setText(findTestObject('Page_t hng  n vt ngon/input_SoDienThoai'), sdt)
		WebUI.setText(findTestObject('Page_t hng  n vt ngon/textarea_DiaChiGiao'), diaChi)
		if (tinhThanh != null && tinhThanh.length() > 0) {
			WebUI.selectOptionByValue(findTestObject('Page_t hng  n vt ngon/select_TinhThanh'), tinhThanh, false)
		}
		if (hinhThuc != null && hinhThuc.length() > 0) {
			WebUI.selectOptionByValue(findTestObject('Page_t hng  n vt ngon/select_HinhThucThanhToan'), hinhThuc, false)
		}
		if (ghiChu != null && ghiChu.length() > 0) {
			WebUI.setText(findTestObject('Page_t hng  n vt ngon/textarea_GhiChu'), ghiChu)
		}
	}

	@Keyword
	def changeOrderStatus(int orderId, String status) {
		WebUI.navigateToUrl("${GlobalVariable.baseUrl}/Admin/DonHangXem/${orderId}")
		WebUI.waitForPageLoad(10)
		TestObject sel = new TestObject('selTt')
		sel.addProperty('xpath', ConditionType.EQUALS, "//select[@name='trangThai']")
		TestObject btn = new TestObject('btnCapNhat')
		btn.addProperty('xpath', ConditionType.EQUALS, "//button[@type='submit' and contains(normalize-space(),'Cập nhật')]")
		WebUI.selectOptionByValue(sel, status, false)
		WebUI.click(btn)
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def createOrderCash(int spId = 24, int sl = 1, String tinh = 'Hà Nội') {
		addToCart(spId, sl)
		WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
		WebUI.waitForPageLoad(10)
		fillShipping('Nguyễn Huy Hoàng', '0348320822', 'Số 10 Cầu Giấy', tinh, 'TienMat', '')
		WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def createOrderMomo(int spId = 24, int sl = 1) {
		addToCart(spId, sl)
		WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
		WebUI.waitForPageLoad(10)
		fillShipping('Nguyễn Huy Hoàng', '0348320822', 'Số 10 Cầu Giấy', 'Hà Nội', 'MoMo', '')
		WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
		WebUI.waitForPageLoad(15)
	}

	@Keyword
	def resetStock(int id, int soLuong) {
		loginAdmin()
		WebUI.navigateToUrl("${GlobalVariable.baseUrl}/Admin/SanPhamSua/${id}")
		WebUI.waitForPageLoad(10)
		TestObject ton = new TestObject('ton').addProperty('id', ConditionType.EQUALS, 'SoLuongTon')
		TestObject btn = new TestObject('btn').addProperty('xpath', ConditionType.EQUALS, "//button[@type='submit']")
		WebUI.setText(ton, soLuong.toString())
		WebUI.click(btn)
		WebUI.waitForPageLoad(10)
		WebUI.navigateToUrl("${GlobalVariable.baseUrl}/Account/Logout")
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def setNumberField(String id, String value) {
		WebUI.executeJavaScript("""
			var el = document.getElementById(arguments[0]);
			if (el) {
				el.value = arguments[1];
				el.dispatchEvent(new Event('input', { bubbles: true }));
				el.dispatchEvent(new Event('change', { bubbles: true }));
			}
		""", Arrays.asList(id, value))
	}

	@Keyword
	def payWithVnpayNcb(String cardNo, String holder, String issueDate, String otp = null) {
		def failStep = { int stepNo, String fileTag, String msg ->
			try { WebUI.takeScreenshot("D:/test_case/minh_chung/vnpay/buoc${stepNo}_${fileTag}.png") } catch (Exception ignored) {}
			com.kms.katalon.core.util.KeywordUtil.markFailedAndStop("VNPAY bước ${stepNo}: ${msg}")
		}
		def jsClick = { TestObject to ->
			def el = com.kms.katalon.core.webui.common.WebUiCommonHelper.findWebElement(to, 10)
			WebUI.executeJavaScript("arguments[0].scrollIntoView({behavior:'instant',block:'center'}); arguments[0].click();", Arrays.asList(el))
		}
		def safeClick = { TestObject to, int stepNo, String fileTag, String errMsg ->
			if (!WebUI.waitForElementClickable(to, 15, FailureHandling.OPTIONAL)) {
				failStep(stepNo, fileTag, errMsg)
			}
			try {
				def el = com.kms.katalon.core.webui.common.WebUiCommonHelper.findWebElement(to, 10)
				WebUI.executeJavaScript("arguments[0].scrollIntoView({behavior:'instant',block:'center'});", Arrays.asList(el))
				WebUI.click(to)
			} catch (Exception e) {
				try { jsClick(to) } catch (Exception ex) { failStep(stepNo, fileTag, errMsg + " (${ex.message})") }
			}
		}

		for (int i = 0; i < 30; i++) {
			String cur = WebUI.getUrl()
			if (cur != null && cur.matches('.*sandbox\\.vnpay(test|ment)\\.vn.*')) { break }
			WebUI.delay(0.5)
		}
		WebUI.verifyMatch(WebUI.getUrl(), '.*sandbox\\.vnpay(test|ment)\\.vn.*', true, FailureHandling.STOP_ON_FAILURE)

		// Bước 1: Kiểm tra ô tìm kiếm hoặc mở mục "Thẻ nội địa và tài khoản ngân hàng"
		TestObject searchBox = new TestObject('searchBank').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder,'Tìm kiếm')]")
		if (!WebUI.waitForElementVisible(searchBox, 5, FailureHandling.OPTIONAL)) {
			TestObject domesticTab = new TestObject('domesticTab').addProperty('xpath', ConditionType.EQUALS, "//*[contains(normalize-space(),'Thẻ nội địa và tài khoản ngân hàng')]")
			safeClick(domesticTab, 1, 'mo_the_noi_dia', "Không mở được mục 'Thẻ nội địa và tài khoản ngân hàng'")
			if (!WebUI.waitForElementVisible(searchBox, 10, FailureHandling.OPTIONAL)) {
				failStep(1, 'khong_thay_o_tim_kiem', "Không thấy ô tìm kiếm ngân hàng theo placeholder 'Tìm kiếm...'")
			}
		}

		// Bước 2: Gõ "NCB" vào ô tìm kiếm bằng phím thật để kích hoạt keyup/input
		try {
			WebUI.click(searchBox)
			WebUI.setText(searchBox, '')
			WebUI.sendKeys(searchBox, 'NCB')
		} catch (Exception e) {
			failStep(2, 'go_tim_kiem_ncb', "Không gõ được 'NCB' vào ô tìm kiếm (${e.message})")
		}
		// Thực tế VNPay dùng <div search-value="ngan hang ncb"><button type="submit" value="NCB"><div style="background-image: url(...ncb.svg)">
		TestObject ncbBtn = new TestObject('ncbBtn').addProperty('xpath', ConditionType.EQUALS, "//div[contains(@search-value,'ncb')]//button | //button[@value='NCB'] | //button[.//div[contains(@style,'ncb')]]")
		if (!WebUI.waitForElementVisible(ncbBtn, 10, FailureHandling.OPTIONAL)) {
			failStep(2, 'khong_thay_logo_ncb', "Không thấy nút ngân hàng NCB sau khi tìm kiếm 'NCB'")
		}

		// Bước 3: Bấm nút NCB và chờ chuyển sang /Ncb/Transaction
		safeClick(ncbBtn, 3, 'bam_ncb_loi', "Không bấm được nút ngân hàng NCB")
		boolean onNcbPage = false
		for (int i = 0; i < 30; i++) {
			String cur = WebUI.getUrl()
			if (cur != null && cur.contains('/Ncb/Transaction')) { onNcbPage = true; break }
			WebUI.delay(0.5)
		}
		if (!onNcbPage) {
			failStep(3, 'khong_vao_ncb_transaction', "Không chuyển sang trang nhập thẻ '/Ncb/Transaction'")
		}

		// Bước 4: Điền 3 ô theo placeholder và xác nhận giá trị hiển thị
		TestObject cardInput = new TestObject('cardByPh').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder,'Nhập số thẻ')]")
		TestObject holderInput = new TestObject('holderByPh').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder,'Nhập tên chủ thẻ')]")
		TestObject dateInput = new TestObject('dateByPh').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder,'MM/YY')]")
		if (!WebUI.waitForElementVisible(cardInput, 15, FailureHandling.OPTIONAL) ||
			!WebUI.waitForElementVisible(holderInput, 10, FailureHandling.OPTIONAL) ||
			!WebUI.waitForElementVisible(dateInput, 10, FailureHandling.OPTIONAL)) {
			failStep(4, 'khong_thay_o_nhap_the', "Không tìm thấy đủ 3 ô nhập thẻ theo placeholder")
		}
		WebUI.setText(cardInput, cardNo)
		WebUI.setText(holderInput, holder)
		WebUI.click(dateInput)
		WebUI.setText(dateInput, '')
		for (int i = 0; i < issueDate.length(); i++) {
			WebUI.sendKeys(dateInput, issueDate.substring(i, i + 1))
		}
		String actualDate = (WebUI.getAttribute(dateInput, 'value') ?: '').trim()
		String expectedDigits = issueDate.replaceAll('[^0-9]', '')
		if (actualDate.replaceAll('[^0-9]', '') != expectedDigits) {
			WebUI.setText(dateInput, '')
			for (int i = 0; i < expectedDigits.length(); i++) {
				WebUI.sendKeys(dateInput, expectedDigits.substring(i, i + 1))
			}
			actualDate = (WebUI.getAttribute(dateInput, 'value') ?: '').trim()
		}
		String actualCard = (WebUI.getAttribute(cardInput, 'value') ?: '').replaceAll('[^0-9]', '')
		String actualHolder = (WebUI.getAttribute(holderInput, 'value') ?: '').trim()
		if (actualCard != cardNo.replaceAll('[^0-9]', '') ||
			!actualHolder.equalsIgnoreCase(holder.trim()) ||
			actualDate.replaceAll('[^0-9]', '') != expectedDigits) {
			failStep(4, 'gia_tri_the_khong_khop', "Giá trị hiển thị sai (card='${actualCard}', holder='${actualHolder}', date='${actualDate}')")
		}

		// Bước 5: Bấm nút "Tiếp tục" rồi bấm "Đồng ý & Tiếp tục" trên popup Điều khoản sử dụng (nếu hiện)
		TestObject btnContinue = new TestObject('btnTiepTuc').addProperty('xpath', ConditionType.EQUALS, "//a[contains(normalize-space(),'Tiếp tục') and not(contains(normalize-space(),'Đồng ý'))] | //button[contains(normalize-space(),'Tiếp tục') and not(contains(normalize-space(),'Đồng ý'))] | //input[@value='Tiếp tục']")
		safeClick(btnContinue, 5, 'bam_tiep_tuc_loi', "Không bấm được nút 'Tiếp tục'")

		TestObject btnAgree = new TestObject('btnDongY').addProperty('xpath', ConditionType.EQUALS, "//a[contains(normalize-space(),'Đồng ý & Tiếp tục')] | //button[contains(normalize-space(),'Đồng ý & Tiếp tục')]")
		if (WebUI.waitForElementVisible(btnAgree, 3, FailureHandling.OPTIONAL)) {
			safeClick(btnAgree, 5, 'bam_dong_y_loi', "Không bấm được nút 'Đồng ý & Tiếp tục' trên popup điều khoản")
		}

		// Bước 6: Chờ tối đa 10s cho 1 trong 3 trạng thái: (a) màn OTP, (b) lỗi thẻ trên NCB, (c) quay về website
		TestObject otpHeader = new TestObject('otpHeader').addProperty('xpath', ConditionType.EQUALS, "//*[contains(normalize-space(),'Xác thực OTP')]")
		TestObject otpInput = new TestObject('otpByPh').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder,'Nhập mã OTP') or contains(@placeholder,'OTP')]")
		TestObject ncbError = new TestObject('ncbErr').addProperty('xpath', ConditionType.EQUALS, "//*[contains(@class,'alert') or contains(@class,'error') or contains(@class,'text-danger')][string-length(normalize-space()) > 0]")
		String state = 'TIMEOUT'
		for (int i = 0; i < 20; i++) {
			String cur = WebUI.getUrl() ?: ''
			if (WebUI.waitForElementVisible(otpInput, 0, FailureHandling.OPTIONAL) || WebUI.waitForElementVisible(otpHeader, 0, FailureHandling.OPTIONAL)) {
				state = 'OTP'; break
			}
			if (!cur.contains('vnpay')) {
				state = 'RETURNED_WEB'; break
			}
			if (WebUI.waitForElementVisible(ncbError, 0, FailureHandling.OPTIONAL)) {
				state = 'NCB_ERROR'; break
			}
			WebUI.delay(0.5)
		}
		com.kms.katalon.core.util.KeywordUtil.logInfo("VNPAY bước 6: Trạng thái sau khi bấm Tiếp tục = ${state}")

		if (otp != null && otp.length() > 0) {
			if (state != 'OTP') {
				failStep(6, 'khong_thay_man_otp', "Cần nhập OTP nhưng không vào được màn 'Xác thực OTP' (trạng thái: ${state})")
			}
			WebUI.setText(otpInput, otp)
			TestObject btnPay = new TestObject('btnThanhToan').addProperty('xpath', ConditionType.EQUALS, "//button[contains(normalize-space(),'Thanh toán') or contains(normalize-space(),'Xác nhận')] | //a[contains(normalize-space(),'Thanh toán')] | //input[@value='Thanh toán' or @value='Xác nhận']")
			safeClick(btnPay, 6, 'bam_thanh_toan_otp_loi', "Không bấm được nút 'Thanh toán' trên màn OTP")
			WebUI.waitForPageLoad(15)
		}

		// Giữ nguyên kiểm tra cuối hàm theo yêu cầu (nếu vẫn ở sandbox khi otp == null hoặc trước khi redirect)
		if (otp == null || otp.length() == 0) {
			WebUI.verifyMatch(WebUI.getUrl(), '.*sandbox\\.vnpay(test|ment)\\.vn.*', true, FailureHandling.OPTIONAL)
		}
	}
}
