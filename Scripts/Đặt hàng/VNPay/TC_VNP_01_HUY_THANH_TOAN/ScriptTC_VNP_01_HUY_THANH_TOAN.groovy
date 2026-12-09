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
CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('Nguyễn Huy Hoàng', '0348320822', 'Lào Cai', 'Hà Nội', 'ChuyenKhoan', '')
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
for (int i = 0; i < 30; i++) {
    String cur = WebUI.getUrl()
    if (cur != null && cur.matches('.*sandbox\\.vnpay(test|ment)\\.vn.*')) { break }
    WebUI.delay(0.5)
}
WebUI.verifyMatch(WebUI.getUrl(), '.*sandbox\\.vnpay(test|ment)\\.vn.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
