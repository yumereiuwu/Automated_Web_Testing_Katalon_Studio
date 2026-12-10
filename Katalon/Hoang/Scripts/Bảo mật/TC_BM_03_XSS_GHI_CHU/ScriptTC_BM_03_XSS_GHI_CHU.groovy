import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.addToCart'(24, 1)
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)
CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('Test XSS', '0348320822', 'Hà Nội', 'Hà Nội', 'TienMat', '<script>alert(1)</script>')
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
WebUI.waitForPageLoad(10)
// Ky vong ban dau duoc dieu chinh: chap nhan website chan bang ASP.NET HttpRequestValidationException
assert WebUI.verifyAlertPresent(2, FailureHandling.OPTIONAL) == false
String html = WebUI.executeJavaScript("return document.documentElement.innerHTML;", null) ?: ''
assert !html.contains('<script>alert(1)</script>')
WebUI.closeBrowser()
