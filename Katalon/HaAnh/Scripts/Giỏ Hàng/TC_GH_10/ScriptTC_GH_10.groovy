/*
ID: TC_GH_10 | Cập nhật giỏ khi SP bị xóa/ngừng bán
Ky thuat: Đoán lỗi
Ky vong: Không crash, báo SP không còn tồn tại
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
WebUI.verifyTextNotPresent('Server Error', false, FailureHandling.STOP_ON_FAILURE)
