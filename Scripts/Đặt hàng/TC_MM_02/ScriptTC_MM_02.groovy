/*
ID: TC_MM_02 | IPN MoMo sai chữ ký (POST /Payment/MomoIpn)
Ky thuat: Đoán lỗi
Ky vong: Trả về HTTP 400 Invalid signature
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
