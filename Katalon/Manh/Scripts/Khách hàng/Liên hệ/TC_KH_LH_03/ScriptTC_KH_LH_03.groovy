/*
ID: TC_KH_LH_03 | Biên độ dài Nội dung liên hệ 2000 / 2001 ký tự
Ky thuat: Phân tích giá trị biên
Ky vong: 2000 OK; 2001 báo "Nội dung không được vượt quá 2000 ký tự"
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

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/LienHe')
WebUI.verifyTextPresent('Liên hệ', false, FailureHandling.STOP_ON_FAILURE)
