import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/GioHang/Them?id=24&sl=1')
String res = WebUI.executeJavaScript("var x=new XMLHttpRequest(); x.open('POST','/GioHang/CapNhat',false); x.setRequestHeader('Content-Type','application/x-www-form-urlencoded'); x.send('id=24&soLuong=5'); return x.status.toString();", null)
WebUI.verifyNotMatch(res, '200', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
