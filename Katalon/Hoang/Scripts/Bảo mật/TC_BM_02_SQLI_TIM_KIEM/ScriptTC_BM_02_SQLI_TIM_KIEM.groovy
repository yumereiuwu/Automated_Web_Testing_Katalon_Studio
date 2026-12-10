import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/SanPham')
WebUI.setText(findTestObject('Page_Trang ch  n vt ngon/input_Tm kim'), "' OR 1=1 --")
WebUI.sendKeys(findTestObject('Page_Trang ch  n vt ngon/input_Tm kim'), Keys.chord(Keys.ENTER))
WebUI.waitForPageLoad(10)
WebUI.verifyTextPresent('Không có sản phẩm phù hợp.', false, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextNotPresent('Server Error', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
