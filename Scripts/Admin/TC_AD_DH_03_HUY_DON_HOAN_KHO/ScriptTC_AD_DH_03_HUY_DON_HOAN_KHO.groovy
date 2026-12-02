import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.resetStock'(27, 4)
WebUI.closeBrowser()
CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.login'('admin@doanvat.vn', 'Admin@123')
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Admin/DonHang')
WebUI.waitForPageLoad(10)
TestObject firstView = new TestObject('firstView')
firstView.addProperty('xpath', ConditionType.EQUALS, "(//a[contains(@href,'/Admin/DonHangXem/')])[1]")
WebUI.click(firstView)
WebUI.waitForPageLoad(10)
TestObject selTt = new TestObject('selTt')
selTt.addProperty('xpath', ConditionType.EQUALS, "//select[@name='trangThai']")
TestObject btnCapNhat = new TestObject('btnCapNhat')
btnCapNhat.addProperty('xpath', ConditionType.EQUALS, "//button[@type='submit' and contains(normalize-space(),'Cập nhật')]")
WebUI.selectOptionByValue(selTt, 'DaHuy', false)
WebUI.click(btnCapNhat)
WebUI.waitForPageLoad(10)
WebUI.verifyTextPresent('Đã hủy', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
