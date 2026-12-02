/*
ID: TC_GH_17 | Them SP khong ton tai id=99999
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/GioHang/Them?id=99999&sl=1')
WebUI.verifyMatch(WebUI.getUrl(), '.*/SanPham.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('Không tìm thấy sản phẩm.', false, FailureHandling.STOP_ON_FAILURE)
