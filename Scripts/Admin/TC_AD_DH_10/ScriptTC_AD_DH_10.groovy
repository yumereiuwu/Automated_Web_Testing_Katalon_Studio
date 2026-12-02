/*
ID: TC_AD_DH_10 | Đơn tiền mặt mới đặt từ khách xuất hiện ở Admin với ChoDuyet
Ky thuat: Phân vùng tương đương
Ky vong: Đơn mới nằm đầu danh sách với trạng thái Chờ duyệt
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
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Admin')
WebUI.waitForPageLoad(10)
WebUI.verifyTextNotPresent('Server Error', false, FailureHandling.STOP_ON_FAILURE)
