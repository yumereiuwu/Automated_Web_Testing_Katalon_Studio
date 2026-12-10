/*
ID: TC_GH_16 | Cap nhat so am -5 trong gio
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
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang')
WebUI.waitForPageLoad(10)
WebUI.executeJavaScript("var e=document.getElementsByName('soLuong')[0]; e.removeAttribute('min');", null)
WebUI.setText(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), '-5')
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/button_Cp nht'))
WebUI.waitForPageLoad(10)
WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '1', 5, FailureHandling.STOP_ON_FAILURE)
