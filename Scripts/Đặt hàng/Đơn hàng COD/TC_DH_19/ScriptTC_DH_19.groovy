/*
ID: TC_DH_19 | Phi ship Lao Cai, Hai Phong, Bac Ninh = 15.000
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/GioHang/Them?id=24&sl=1')
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang')
WebUI.waitForPageLoad(10)
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)
for (String tinh : ['Lào Cai', 'Hải Phòng', 'Bắc Ninh']) {
    WebUI.selectOptionByValue(findTestObject('Page_t hng  n vt ngon/select_TinhThanh'), tinh, false)
    WebUI.verifyElementAttributeValue(findTestObject('Page_t hng  n vt ngon/input_PhiVanChuyen'), 'value', '15000', 5, FailureHandling.STOP_ON_FAILURE)
}
