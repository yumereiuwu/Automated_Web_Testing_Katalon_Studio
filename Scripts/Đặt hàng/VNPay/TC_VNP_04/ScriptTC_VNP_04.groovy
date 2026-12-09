/*
ID: TC_VNP_04 | /Vnpay/Return với vnp_SecureHash sai
Ky thuat: Đoán lỗi
Ky vong: Bị từ chối vì sai chữ ký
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
CustomKeywords.'vn.doanvat.WebHelpers.createOrderCash'(24, 1, 'Hà Nội')
String hoanTatUrl = WebUI.getUrl()
String orderId = (hoanTatUrl =~ /HoanTat\/(\d+)/)[0][1]
String bodyText = WebUI.executeJavaScript("return document.body.innerText;", null) ?: ''
String maDon = (bodyText =~ /(DH[0-9A-Za-z]+)/)[0][1]
WebUI.navigateToUrl(GlobalVariable.baseUrl + "/Vnpay/Return?vnp_TxnRef=${maDon}&vnp_ResponseCode=00&vnp_SecureHash=SAI_CHU_KY")
WebUI.waitForPageLoad(10)
WebUI.verifyTextNotPresent('thanh toán thành công', false, FailureHandling.STOP_ON_FAILURE)
CustomKeywords.'vn.doanvat.WebHelpers.loginAdmin'()
WebUI.navigateToUrl(GlobalVariable.baseUrl + "/Admin/DonHangXem/${orderId}")
WebUI.waitForPageLoad(10)
WebUI.verifyTextNotPresent('DaThanhToan', false, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextNotPresent('Đã thanh toán', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
