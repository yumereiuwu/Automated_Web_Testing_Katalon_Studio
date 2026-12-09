/*
ID: TC_DN_09 | Dang xuat khoi he thong
*/
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

WebUI.openBrowser('')
WebUI.maximizeWindow()
CustomKeywords.'vn.doanvat.WebHelpers.login'('an@gmail.com', '123456')
WebUI.waitForElementPresent(new com.kms.katalon.core.testobject.TestObject('logout').addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, "//a[contains(@href,'Logout')]"), 10, FailureHandling.OPTIONAL)

WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Account/Logout')
for (int i = 0; i < 20; i++) {
    String cur = WebUI.getUrl()
    if (cur != null && !cur.contains('/Account/Logout')) { break }
    WebUI.delay(0.5)
}
WebUI.waitForPageLoad(10)
WebUI.waitForElementPresent(new com.kms.katalon.core.testobject.TestObject('loginLink').addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, "//a[contains(@href,'/Account/Login')]"), 10, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('ĐĂNG NHẬP', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
