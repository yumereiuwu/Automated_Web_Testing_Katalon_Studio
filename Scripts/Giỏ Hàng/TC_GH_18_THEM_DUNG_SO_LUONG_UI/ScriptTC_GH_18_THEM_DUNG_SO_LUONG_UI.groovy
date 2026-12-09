/*
ID: TC_GH_18 | Nhap so luong 3 tren UI va bam Them vao gio -> giu nguyen trang ChiTiet, them dung SL=3
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/SanPham/ChiTiet/24')

TestObject qty = new TestObject('qty').addProperty('id', ConditionType.EQUALS, 'soLuongMua')
TestObject btn = new TestObject('btnThem').addProperty('id', ConditionType.EQUALS, 'btnThemGio')
TestObject badge = new TestObject('badge').addProperty('xpath', ConditionType.EQUALS, "//span[contains(@class,'snack-cart-badge')]")

WebUI.setText(qty, '3')
WebUI.click(btn)
WebUI.waitForPageLoad(10)

WebUI.verifyMatch(WebUI.getUrl(), '.*/SanPham/ChiTiet/24.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('vào giỏ hàng thành công!', false, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementText(badge, '3', FailureHandling.STOP_ON_FAILURE)

WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '3', 5, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
