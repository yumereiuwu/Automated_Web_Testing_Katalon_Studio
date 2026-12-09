/*
ID: TC_AD_PQ_02 | User thuong POST /Admin/DonHangTrangThai | Doan loi | Bi chan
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
CustomKeywords.'vn.doanvat.WebHelpers.login'('khachtest@doanvat.vn', 'Test@1234')
String status = WebUI.executeJavaScript("var x=new XMLHttpRequest(); x.open('POST','/Admin/DonHangTrangThai',false); x.setRequestHeader('Content-Type','application/x-www-form-urlencoded'); x.send('id=1&trangThai=DaGiao'); return x.responseURL;", null)
WebUI.verifyMatch(status, '.*/Account/Login.*', true, FailureHandling.STOP_ON_FAILURE)
