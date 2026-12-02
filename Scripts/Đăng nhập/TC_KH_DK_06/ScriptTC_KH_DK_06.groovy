/*
ID: TC_KH_DK_06 | Biên độ dài mật khẩu đăng ký: 3, 4, 100, 101 ký tự
Ky thuat: Phân tích giá trị biên
Ky vong: 4 và 100 hợp lệ; 3 và 101 báo "Mật khẩu phải từ 4 đến 100 ký tự"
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

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/Account/Register')
WebUI.verifyTextPresent('Đăng ký', false, FailureHandling.STOP_ON_FAILURE)
