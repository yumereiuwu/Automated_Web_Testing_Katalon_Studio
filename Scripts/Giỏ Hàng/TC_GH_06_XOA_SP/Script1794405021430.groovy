import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')
WebUI.maximizeWindow()

WebUI.navigateToUrl('http://localhost:61445/SanPham/ChiTiet/26')
WebUI.waitForPageLoad(10)
WebUI.delay(2)

WebUI.click(findTestObject('Page_Bnh danisa 908g  n vt ngon/button_btnThemGio'))
WebUI.waitForPageLoad(10)
WebUI.delay(2)

// Đã sang giỏ, sản phẩm có trong giỏ
WebUI.navigateToUrl('http://localhost:61445/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementPresent(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 5, FailureHandling.STOP_ON_FAILURE)

// Cuộn tới nút Xóa rồi bấm
WebUI.scrollToElement(findTestObject('Page_Gi hng  n vt ngon/button_Xa'), 5)
WebUI.delay(2)
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/button_Xa'))
WebUI.waitForPageLoad(10)
WebUI.delay(2)

// Sau khi xóa: giỏ trống
WebUI.verifyTextPresent('Giỏ hàng đang trống', false, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyElementNotPresent(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 5, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)
WebUI.closeBrowser()
