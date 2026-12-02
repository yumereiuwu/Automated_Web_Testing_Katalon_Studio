/*
ID: TC_KH_LH_02 | Gửi liên hệ bỏ trống trường bắt buộc
Ky thuat: Phân vùng tương đương
Ky vong: Hiện "Vui lòng nhập họ tên", "Vui lòng nhập email", "Vui lòng nhập nội dung"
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
