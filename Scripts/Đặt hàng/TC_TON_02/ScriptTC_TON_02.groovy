/*
ID: TC_TON_02 | Hoàn SoLuongTon khi đơn chuyển DaHuy
Ky thuat: Chuyển trạng thái
Ky vong: Tồn kho được hoàn lại thành 4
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
CustomKeywords.'vn.doanvat.WebHelpers.loginAdmin'()
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Admin/DonHang')
WebUI.waitForPageLoad(10)
WebUI.click(new TestObject('v').addProperty('xpath', ConditionType.EQUALS, "(//a[contains(@href,'/Admin/DonHangXem/')])[1]"))
WebUI.waitForPageLoad(10)
WebUI.selectOptionByValue(new TestObject('s').addProperty('xpath', ConditionType.EQUALS, "//select[@name='trangThai']"), 'DaHuy', false)
WebUI.click(new TestObject('b').addProperty('xpath', ConditionType.EQUALS, "//button[@type='submit' and contains(normalize-space(),'Cập nhật')]"))
WebUI.waitForPageLoad(10)
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/SanPham/ChiTiet/27')
WebUI.waitForPageLoad(10)
WebUI.verifyTextPresent('4', false, FailureHandling.STOP_ON_FAILURE)
