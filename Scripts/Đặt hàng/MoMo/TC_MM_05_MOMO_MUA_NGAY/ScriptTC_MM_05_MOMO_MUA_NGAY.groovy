/*
ID: TC_MM_05 | Bam Mua ngay -> chon thanh toan MoMo -> chuyen sang cong QR MoMo
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/SanPham/ChiTiet/24')
TestObject btnMuaNgay = new TestObject('btnMuaNgay').addProperty('id', ConditionType.EQUALS, 'btnMuaNgay')
WebUI.click(btnMuaNgay)
WebUI.waitForPageLoad(10)

CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('Nguyen Van A', '0348320822', 'Ha Noi', 'Hà Nội', 'MoMo', '')
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
WebUI.waitForPageLoad(15)

WebUI.verifyElementPresent(findTestObject('Page_Cng thanh ton MoMo/a_backButton'), 20, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
