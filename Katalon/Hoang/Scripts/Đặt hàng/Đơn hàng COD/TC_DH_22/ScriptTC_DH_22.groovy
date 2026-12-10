/*
ID: TC_DH_22 | Server tinh lai phi ship khi JS sua PhiVanChuyen=0
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/GioHang/Them?id=27&sl=1')
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang')
WebUI.waitForPageLoad(10)
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)
CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('Nguyen A', '0348320822', 'Ha Noi', 'Hà Nội', 'TienMat', '')
WebUI.executeJavaScript("document.getElementById('PhiVanChuyen').value='0';", null)
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
WebUI.waitForPageLoad(10)
WebUI.verifyTextPresent('55.000', false, FailureHandling.STOP_ON_FAILURE)
