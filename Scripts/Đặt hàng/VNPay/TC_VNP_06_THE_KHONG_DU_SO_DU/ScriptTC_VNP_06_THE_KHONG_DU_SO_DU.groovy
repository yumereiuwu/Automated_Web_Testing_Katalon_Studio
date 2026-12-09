/*
ID: TC_VNP_06 | VNPay Sandbox the NCB khong du so du (9704195798459170488)
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.addToCart'(24, 1)
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)
CustomKeywords.'vn.doanvat.WebHelpers.fillShipping'('Nguyen Van A', '0348320822', 'Ha Noi', 'Hà Nội', 'ChuyenKhoan', '')
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
for (int i = 0; i < 30; i++) {
    String cur = WebUI.getUrl()
    if ((cur != null) && cur.contains('vnpay')) { break }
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
WebUI.setText(findTestObject('Page_Thanh ton qua Ngn hng NCB/input_Nhp s th'), '9704195798459170488')
WebUI.setText(findTestObject('Page_Thanh ton qua Ngn hng NCB/input_Nhp tn ch th (khng du)'), 'NGUYEN VAN A')
WebUI.setText(findTestObject('Page_Thanh ton qua Ngn hng NCB/input_MM_YY'), '07/15')

WebUI.waitForElementClickable(findTestObject('Page_Thanh ton qua Ngn hng NCB/span_Tip tc'), 10, FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Page_Thanh ton qua Ngn hng NCB/span_Tip tc'))

if (WebUI.waitForElementClickable(findTestObject('Page_Thanh ton qua Ngn hng NCB/span_ng   Tip tc'), 3, FailureHandling.OPTIONAL)) {
    WebUI.click(findTestObject('Page_Thanh ton qua Ngn hng NCB/span_ng   Tip tc'))
}
WebUI.delay(2)
WebUI.waitForPageLoad(10)

WebUI.verifyTextNotPresent('thanh toán thành công', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
