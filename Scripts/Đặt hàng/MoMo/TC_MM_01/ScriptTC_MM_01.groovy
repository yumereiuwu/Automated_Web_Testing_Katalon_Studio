/*
ID: TC_MM_01 | Goi thang /Payment/MomoReturn khong qua cong | BUG_01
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
CustomKeywords.'vn.doanvat.WebHelpers.createOrderCash'(24, 1, 'Hà Nội')
String hoanTatUrl = WebUI.getUrl()
String orderId = (hoanTatUrl =~ /HoanTat\/(\d+)/)[0][1]
WebUI.navigateToUrl(GlobalVariable.baseUrl + "/Payment/MomoReturn?id=${orderId}")
WebUI.waitForPageLoad(10)
WebUI.verifyTextNotPresent('Thanh toán MoMo thành công!', false, FailureHandling.STOP_ON_FAILURE)
CustomKeywords.'vn.doanvat.WebHelpers.loginAdmin'()
WebUI.navigateToUrl(GlobalVariable.baseUrl + "/Admin/DonHangXem/${orderId}")
WebUI.waitForPageLoad(10)
WebUI.verifyTextNotPresent('DaThanhToan', false, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextNotPresent('Đã thanh toán', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
