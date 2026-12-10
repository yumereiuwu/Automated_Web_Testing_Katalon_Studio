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

WebUI.navigateToUrl('http://localhost:61445/GioHang/Them?id=24&sl=1')
WebUI.waitForPageLoad(10)
WebUI.navigateToUrl('http://localhost:61445/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.delay(2)

WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/DonHang/DatHang.*', true, FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Page_t hng  n vt ngon/input_TenKhachHang'), 'Nguyễn Huy Hoàng')
WebUI.setText(findTestObject('Page_t hng  n vt ngon/input_SoDienThoai'), '0348320822')
WebUI.setText(findTestObject('Page_t hng  n vt ngon/textarea_DiaChiGiao'), 'Thành phố lào cai')
WebUI.selectOptionByValue(findTestObject('Page_t hng  n vt ngon/select_TinhThanh'), 'Hà Nội', false)
WebUI.selectOptionByValue(findTestObject('Page_t hng  n vt ngon/select_HinhThucThanhToan'), 'MoMo', false)
WebUI.delay(1)

WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))

// 1. Chờ vào cổng MoMo
WebUI.waitForElementPresent(findTestObject('Page_Cng thanh ton MoMo/a_backButton'), 30, FailureHandling.STOP_ON_FAILURE)
println('Cổng MoMo URL: ' + WebUI.getUrl())
WebUI.verifyElementPresent(findTestObject('Page_Cng thanh ton MoMo/a_HU GIAO DCH'), 10, FailureHandling.STOP_ON_FAILURE)
WebUI.delay(2)

// 2. Bấm nút trên cổng MoMo như luồng đã record
WebUI.click(findTestObject('Page_Cng thanh ton MoMo/a_HU GIAO DCH'))

// 3. Chờ trang thanh toán thành công (tối đa 30s)
WebUI.waitForElementPresent(findTestObject('Page_Thanh ton MoMo thnh cng  n vt ngon/a_Tip tc mua sm'), 30, FailureHandling.STOP_ON_FAILURE)
WebUI.waitForPageLoad(15)
println('Trang kết quả URL: ' + WebUI.getUrl())
WebUI.takeScreenshot('D:/test_case/tc08_momo_thanh_cong.png')

// 4. Kết quả: hiện trang thanh toán thành công
WebUI.verifyElementPresent(findTestObject('Page_Thanh ton MoMo thnh cng  n vt ngon/a_Tip tc mua sm'), 10, FailureHandling.STOP_ON_FAILURE)
String body = WebUI.executeJavaScript("return document.body.innerText", null)
// BUG_01: Ky vong DUNG la KHONG hien Thanh toan MoMo thanh cong khi bam Huy
WebUI.verifyTextNotPresent('Thanh toán MoMo thành công!', false, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)
WebUI.closeBrowser()
