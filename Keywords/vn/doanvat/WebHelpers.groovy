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
		WebUI.waitForPageLoad(10)
	}

	@Keyword
	def loginAdmin() {
		login('admin@doanvat.vn', 'Admin@123')
	}

	@Keyword
	def addToCart(int id, int sl = 1) {
		WebUI.navigateToUrl("${GlobalVariable.baseUrl}/GioHang/Them?id=${id}&sl=${sl}")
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
}
