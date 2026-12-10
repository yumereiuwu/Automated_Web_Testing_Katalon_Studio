/*
ID: TC_DH_11 | Bien do dai DiaChiGiao/GhiChu/Ten/SDT (Data Binding)
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

def data = findTestData('Data Files/BoundaryData')
for (int row = 1; row <= data.getRowNumbers(); row++) {
    String field = data.getValue('field', row)
    int len = Integer.parseInt(data.getValue('length', row))
    String exp = data.getValue('expectedMsg', row)
    CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/GioHang/Them?id=24&sl=1')
    WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang')
    WebUI.waitForPageLoad(10)
    WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
    WebUI.waitForPageLoad(10)
    String val = 'a' * len
    CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('Nguyen A', '0348320822', 'Ha Noi', 'Hà Nội', 'TienMat', '')
    WebUI.executeJavaScript("var el=document.getElementsByName(arguments[0])[0]; el.removeAttribute('maxlength'); el.value=arguments[1]; if(el.form) el.form.noValidate=true;", Arrays.asList(field, val))
    WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
    WebUI.waitForPageLoad(10)
    if (exp == 'OK') {
        WebUI.verifyMatch(WebUI.getUrl(), '.*/DonHang/HoanTat.*', true, FailureHandling.STOP_ON_FAILURE)
    } else {
        WebUI.verifyTextPresent(exp, false, FailureHandling.STOP_ON_FAILURE)
    }
    WebUI.closeBrowser()
}
