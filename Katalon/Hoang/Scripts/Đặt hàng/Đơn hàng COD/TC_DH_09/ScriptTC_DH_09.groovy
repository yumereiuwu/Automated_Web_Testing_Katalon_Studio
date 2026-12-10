/*
ID: TC_DH_09 | Nhập Số điện thoại sai định dạng ('abc')
Ky thuat: Đoán lỗi
Ky vong: Báo lỗi định dạng SĐT không hợp lệ
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.addToCart'(24, 1)
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)
CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('Nguyen A', 'abc', 'Ha Noi', 'Hà Nội', 'TienMat', '')
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
WebUI.waitForPageLoad(10)
WebUI.verifyNotMatch(WebUI.getUrl(), '.*/DonHang/HoanTat.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
