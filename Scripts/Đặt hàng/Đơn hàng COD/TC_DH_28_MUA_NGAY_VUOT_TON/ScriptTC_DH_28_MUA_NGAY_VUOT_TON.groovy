/*
ID: TC_DH_28 | Bam Mua ngay voi SL=999 vuot ton kho -> giu lai ChiTiet va bao loi
*/
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/SanPham/ChiTiet/27')

TestObject qty = new TestObject('qty').addProperty('id', ConditionType.EQUALS, 'soLuongMua')
TestObject btnMuaNgay = new TestObject('btnMuaNgay').addProperty('id', ConditionType.EQUALS, 'btnMuaNgay')

WebUI.executeJavaScript("document.getElementById('soLuongMua').removeAttribute('max');", null)
WebUI.setText(qty, '999')
WebUI.click(btnMuaNgay)
WebUI.waitForPageLoad(10)

WebUI.verifyMatch(WebUI.getUrl(), '.*/SanPham/ChiTiet/27.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('Không đủ hàng trong kho', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
