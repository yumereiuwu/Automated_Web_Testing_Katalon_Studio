/*
ID: TC_GH_11 | Them trung SP id=27 sl=2 roi sl=1 | Phan vung tuong duong
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/GioHang/Them?id=27&sl=2')
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang/Them?id=27&sl=1')
WebUI.waitForPageLoad(10)
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '3', 5, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('120.000', false, FailureHandling.STOP_ON_FAILURE)
