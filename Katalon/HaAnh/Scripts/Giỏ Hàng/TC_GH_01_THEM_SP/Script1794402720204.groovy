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

WebUI.navigateToUrl('http://localhost:61445/SanPham/ChiTiet/27')

WebUI.waitForPageLoad(10)

WebUI.delay(2)

WebUI.verifyTextPresent('Bánh cosy', false, FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Page_Bnh cosy  n vt ngon/button_Thm vo gi'))

WebUI.waitForPageLoad(10)

WebUI.delay(2)

// Thêm vào giỏ giữ nguyên ở trang Chi tiết sản phẩm và hiện thông báo thành công
WebUI.verifyMatch(WebUI.getUrl(), '.*/SanPham/ChiTiet/27.*', true, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('vào giỏ hàng thành công!', false, FailureHandling.STOP_ON_FAILURE)

WebUI.navigateToUrl('http://localhost:61445/GioHang')

WebUI.waitForPageLoad(10)

WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('Bánh cosy', false, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('40.000', false, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextNotPresent('Giỏ hàng đang trống', false, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)

WebUI.closeBrowser()