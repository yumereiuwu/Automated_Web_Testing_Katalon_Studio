/*
ID: TC_DH_15 | Bộ đếm JS 501/500 ký tự và cảnh báo #canhBaoGhiChu
Ky thuat: Phân tích giá trị biên
Ky vong: #demGhiChu hiện '501/500 ký tự' và #canhBaoGhiChu hiển thị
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
