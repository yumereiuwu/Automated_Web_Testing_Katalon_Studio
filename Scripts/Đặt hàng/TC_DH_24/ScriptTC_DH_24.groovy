/*
ID: TC_DH_24 | Xoa gio sau khi dat tien mat thanh cong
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
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyTextPresent('Giỏ hàng đang trống', false, FailureHandling.STOP_ON_FAILURE)
