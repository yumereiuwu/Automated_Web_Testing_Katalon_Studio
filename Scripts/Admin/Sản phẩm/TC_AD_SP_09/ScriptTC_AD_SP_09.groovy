/*
ID: TC_AD_SP_09 | Biên PhanTramGiam: 0, 100, 101, -1
Ky thuat: Phân tích giá trị biên
Ky vong (CAN XAC NHAN): 0 và 100 hợp lệ; 101 và -1 bị từ chối có kiểm soát, không Server Error 500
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
CustomKeywords.'vn.doanvat.WebHelpers.loginAdmin'()
for (String v : ['0', '100', '101', '-1']) {
    WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Admin/SanPhamTao')
    WebUI.waitForPageLoad(10)
    WebUI.setText(new TestObject('t').addProperty('id', ConditionType.EQUALS, 'TenSanPham'), 'SP Giam ' + v)
    WebUI.selectOptionByIndex(new TestObject('dm').addProperty('id', ConditionType.EQUALS, 'MaDanhMuc'), 1)
    CustomKeywords.'vn.doanvat.WebHelpers.setNumberField'('PhanTramGiam', v)
    WebUI.click(new TestObject('b').addProperty('xpath', ConditionType.EQUALS, "//button[@type='submit']"))
    WebUI.delay(1)
    WebUI.waitForPageLoad(10)
    WebUI.verifyTextNotPresent('Server Error', false, FailureHandling.STOP_ON_FAILURE)
}
WebUI.closeBrowser()
