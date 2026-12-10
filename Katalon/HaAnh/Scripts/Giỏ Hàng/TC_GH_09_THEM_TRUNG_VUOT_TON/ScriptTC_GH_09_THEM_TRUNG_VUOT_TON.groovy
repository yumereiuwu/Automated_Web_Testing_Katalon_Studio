import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.resetStock'(27, 4)
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang/Them?id=27&sl=3')
WebUI.waitForPageLoad(10)
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/GioHang/Them?id=27&sl=3')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/SanPham/ChiTiet/27.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('Số lượng trong giỏ vượt tồn kho', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
