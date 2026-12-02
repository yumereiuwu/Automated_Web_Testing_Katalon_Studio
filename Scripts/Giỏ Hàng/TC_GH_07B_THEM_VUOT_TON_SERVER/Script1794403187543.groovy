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

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.resetStock'(27, 4)
WebUI.closeBrowser()
CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.resetStock'(27, 4)

WebUI.maximizeWindow()

// Gọi thẳng URL, bỏ qua giới hạn của ô input trên giao diện
WebUI.navigateToUrl('http://localhost:61445/GioHang/Them?id=27&sl=5')

WebUI.waitForPageLoad(10)

WebUI.delay(2)

// Server chuyển về trang chi tiết sản phẩm
WebUI.verifyMatch(WebUI.getUrl(), '.*/SanPham/ChiTiet/27.*', true, FailureHandling.STOP_ON_FAILURE)

// Thông báo từ TempData["Msg"]
WebUI.verifyTextPresent('Không đủ hàng trong kho', false, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('tồn: 4', false, FailureHandling.STOP_ON_FAILURE)

// Giỏ hàng vẫn trống
WebUI.navigateToUrl('http://localhost:61445/GioHang')

WebUI.waitForPageLoad(10)

WebUI.verifyTextPresent('Giỏ hàng đang trống', false, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)

WebUI.closeBrowser()