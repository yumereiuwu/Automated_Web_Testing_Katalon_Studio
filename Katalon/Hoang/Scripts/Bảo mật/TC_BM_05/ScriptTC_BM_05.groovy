/*
ID: TC_BM_05 | Responsive 375px khong tran ngang
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
WebUI.setViewPortSize(375, 812)
for (String p : ['/', '/SanPham', '/GioHang']) {
    WebUI.navigateToUrl(GlobalVariable.baseUrl + p)
    WebUI.waitForPageLoad(10)
    String ok = WebUI.executeJavaScript("return (document.documentElement.scrollWidth <= document.documentElement.clientWidth + 2).toString();", null)
    WebUI.verifyMatch(ok, 'true', false, FailureHandling.STOP_ON_FAILURE)
}
