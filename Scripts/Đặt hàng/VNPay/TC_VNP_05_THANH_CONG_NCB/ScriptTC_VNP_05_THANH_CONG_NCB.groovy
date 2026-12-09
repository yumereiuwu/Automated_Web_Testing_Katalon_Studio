 /*
ID: TC_VNP_05 | VNPay Sandbox chon NCB thanh cong (9704198526191432198, OTP 123456)
*/ import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import org.openqa.selenium.Keys as Keys
import internal.GlobalVariable as GlobalVariable

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/')
WebUI.waitForPageLoad(10)

CustomKeywords.'vn.doanvat.WebHelpers.addToCart'(24, 1)
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)

CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('nguyễn huy hoàng', '0348320822', 'đâ', 'Hà Nội', 'ChuyenKhoan', '')
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))

for (int i = 0; i < 30; i++) {
    String cur = WebUI.getUrl()
    if ((cur != null) && cur.contains('vnpay')) {
        break
    }
    WebUI.delay(0.5)
}

if (!WebUI.waitForElementVisible(findTestObject('Page_Chn phng thc thanh ton (Test)/input_Tm kim'), 5, FailureHandling.OPTIONAL)) {
    WebUI.click(findTestObject('Page_Chn phng thc thanh ton (Test)/div_Th ni a v ti khon ngn hng'))
}
WebUI.waitForElementVisible(findTestObject('Page_Chn phng thc thanh ton (Test)/input_Tm kim'), 10, FailureHandling.STOP_ON_FAILURE)
WebUI.setText(findTestObject('Page_Chn phng thc thanh ton (Test)/input_Tm kim'), 'NCB')

WebUI.waitForElementClickable(findTestObject('Page_Chn phng thc thanh ton (Test)/div_list-bank-item-inner'), 10, FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Page_Chn phng thc thanh ton (Test)/div_list-bank-item-inner'))

WebUI.waitForElementVisible(findTestObject('Page_Thanh ton qua Ngn hng NCB/input_Nhp s th'), 15, FailureHandling.STOP_ON_FAILURE)
WebUI.setText(findTestObject('Page_Thanh ton qua Ngn hng NCB/input_Nhp s th'), '9704198526191432198')
WebUI.setText(findTestObject('Page_Thanh ton qua Ngn hng NCB/input_Nhp tn ch th (khng du)'), 'NGUYEN VAN A')
WebUI.setText(findTestObject('Page_Thanh ton qua Ngn hng NCB/input_MM_YY'), '07/15')

WebUI.waitForElementClickable(findTestObject('Page_Thanh ton qua Ngn hng NCB/span_Tip tc'), 10, FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Page_Thanh ton qua Ngn hng NCB/span_Tip tc'))

WebUI.waitForElementClickable(findTestObject('Page_Thanh ton qua Ngn hng NCB/span_ng   Tip tc'), 10, FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Page_Thanh ton qua Ngn hng NCB/span_ng   Tip tc'))

WebUI.waitForElementVisible(findTestObject('Page_Xc thc OTP/input_Nhp m OTP'), 15, FailureHandling.STOP_ON_FAILURE)
WebUI.setText(findTestObject('Page_Xc thc OTP/input_Nhp m OTP'), '123456')
WebUI.waitForElementClickable(findTestObject('Page_Xc thc OTP/span_Thanh ton'), 10, FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Page_Xc thc OTP/span_Thanh ton'))

for (int i = 0; i < 30; i++) {
    String cur = WebUI.getUrl()
    if ((cur != null) && cur.contains('/DonHang/HoanTat')) {
        break
    }
    WebUI.delay(0.5)
}
WebUI.waitForPageLoad(15)
WebUI.verifyMatch(WebUI.getUrl(), '.*/DonHang/HoanTat.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('thanh toán thành công', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()

