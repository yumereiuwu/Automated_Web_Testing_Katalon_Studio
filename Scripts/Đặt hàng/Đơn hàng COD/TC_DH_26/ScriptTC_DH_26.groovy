/*
ID: TC_DH_26 | Hết hàng ở bước POST DatHang
Ky thuat: Đoán lỗi
Ky vong: Ở lại DatHang, hiện "Sản phẩm ... không đủ tồn kho."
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
CustomKeywords.'vn.doanvat.WebHelpers.resetStock'(27, 1)
CustomKeywords.'vn.doanvat.WebHelpers.addToCart'(27, 1)
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)
CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('Nguyen A', '0348320822', 'Ha Noi', 'Hà Nội', 'TienMat', '')
CustomKeywords.'vn.doanvat.WebHelpers.resetStock'(27, 0)
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/DonHang/DatHang')
WebUI.waitForPageLoad(10)
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
WebUI.waitForPageLoad(10)
WebUI.verifyTextPresent('không đủ tồn kho', false, FailureHandling.STOP_ON_FAILURE)
CustomKeywords.'vn.doanvat.WebHelpers.resetStock'(27, 4)
