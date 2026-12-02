/*
ID: TC_TON_01 | Trừ SoLuongTon sau khi đặt hàng (id=27 tồn 4, mua 2 còn 2)
Ky thuat: Chuyển trạng thái
Ky vong: Tồn kho giảm còn 2 (qua trigger trg_SauDatHang)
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
CustomKeywords.'vn.doanvat.WebHelpers.resetStock'(27, 4)
CustomKeywords.'vn.doanvat.WebHelpers.createOrderCash'(27, 2, 'Hà Nội')
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/SanPham/ChiTiet/27')
WebUI.waitForPageLoad(10)
WebUI.verifyTextPresent('2', false, FailureHandling.STOP_ON_FAILURE)
CustomKeywords.'vn.doanvat.WebHelpers.resetStock'(27, 4)
