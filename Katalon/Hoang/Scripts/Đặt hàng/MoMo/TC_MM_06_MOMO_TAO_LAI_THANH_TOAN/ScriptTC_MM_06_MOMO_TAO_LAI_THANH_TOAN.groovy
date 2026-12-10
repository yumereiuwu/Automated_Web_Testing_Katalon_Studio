/*
ID: TC_MM_06 | Don MoMo chua thanh toan -> vao HoanTat bam Tao lai thanh toan MoMo
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.createOrderMomo'(24, 1)
WebUI.verifyElementPresent(findTestObject('Page_Cng thanh ton MoMo/a_backButton'), 20, FailureHandling.STOP_ON_FAILURE)

// Quay lai trang don hang cho thanh toan va thu bam Tao lai thanh toan MoMo
WebUI.back()
WebUI.waitForPageLoad(10)
TestObject btnRetry = new TestObject('btnRetry').addProperty('xpath', ConditionType.EQUALS, "//a[contains(@href,'/Payment/MomoCreate')]")
if (WebUI.verifyElementPresent(btnRetry, 5, FailureHandling.OPTIONAL)) {
    WebUI.click(btnRetry)
    WebUI.waitForPageLoad(15)
    WebUI.verifyElementPresent(findTestObject('Page_Cng thanh ton MoMo/a_backButton'), 20, FailureHandling.STOP_ON_FAILURE)
}
WebUI.closeBrowser()
