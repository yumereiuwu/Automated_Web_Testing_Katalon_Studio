/*
ID: TC_DH_27 | Bam Mua ngay voi SL=2 -> chuyen thang sang /DonHang/DatHang
*/
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/SanPham/ChiTiet/24')

TestObject qty = new TestObject('qty').addProperty('id', ConditionType.EQUALS, 'soLuongMua')
TestObject btnMuaNgay = new TestObject('btnMuaNgay').addProperty('id', ConditionType.EQUALS, 'btnMuaNgay')

WebUI.setText(qty, '2')
WebUI.click(btnMuaNgay)
WebUI.waitForPageLoad(10)

WebUI.verifyMatch(WebUI.getUrl(), '.*/DonHang/DatHang.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('× 2', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
