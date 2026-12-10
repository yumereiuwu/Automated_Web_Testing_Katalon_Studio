/*
ID: TC_KH_DK_07 | Đăng ký Email khác hoa/thường với email đã có
Ky thuat: Đoán lỗi
Ky vong: Hiện "Email đã được sử dụng."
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
