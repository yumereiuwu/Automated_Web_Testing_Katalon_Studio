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

// Thêm sản phẩm vào giỏ bằng URL (id=24), tự chuyển sang /GioHang
WebUI.navigateToUrl('http://localhost:61445/GioHang/Them?id=24&sl=1')
WebUI.waitForPageLoad(10)
WebUI.navigateToUrl('http://localhost:61445/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.delay(2)

// Sang trang đặt hàng
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/DonHang/DatHang.*', true, FailureHandling.STOP_ON_FAILURE)

// Dropdown tỉnh/thành
TestObject selTinh = new TestObject('selTinh')
selTinh.addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, "//select[@name='TinhThanh']")

// Đổi sang TP.HCM rồi về Hà Nội để chắc chắn sự kiện onchange được kích hoạt
WebUI.selectOptionByLabel(selTinh, 'TP. Hồ Chí Minh', false)
WebUI.delay(1)
WebUI.selectOptionByLabel(selTinh, 'Hà Nội', false)
WebUI.delay(2)

// Kết quả: phí vận chuyển = 15.000
String body = WebUI.executeJavaScript("return document.body.innerText", null)
WebUI.verifyMatch(body, '(?s).*15[.,]?000.*', true, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)
WebUI.closeBrowser()
