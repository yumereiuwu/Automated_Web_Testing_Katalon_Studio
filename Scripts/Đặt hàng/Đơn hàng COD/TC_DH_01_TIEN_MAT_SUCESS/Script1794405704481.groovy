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

// Vào thẳng trang chi tiết Bánh Bông Lan Hura 25g (id=24)
WebUI.navigateToUrl('http://localhost:61445/SanPham/ChiTiet/24')
WebUI.waitForPageLoad(10)
WebUI.delay(2)

// Thêm vào giỏ, tự chuyển sang /GioHang
WebUI.click(findTestObject('Page_Bnh Bng Lan Hura 25g  n vt ngon/button_btnThemGio'))
WebUI.waitForPageLoad(10)
WebUI.navigateToUrl('http://localhost:61445/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.delay(2)

// Sang trang đặt hàng
WebUI.click(findTestObject('Page_Gi hng  n vt ngon/a_t hng  Thanh ton'))
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/DonHang/DatHang.*', true, FailureHandling.STOP_ON_FAILURE)

// Điền thông tin nhận hàng
WebUI.setText(findTestObject('Page_t hng  n vt ngon/input_TenKhachHang'), 'Nguyễn Huy Hoàng')
WebUI.setText(findTestObject('Page_t hng  n vt ngon/input_SoDienThoai'), '0348320822')
WebUI.setText(findTestObject('Page_t hng  n vt ngon/textarea_DiaChiGiao'), 'Thành phố lào cai')
WebUI.selectOptionByValue(findTestObject('Page_t hng  n vt ngon/select_TinhThanh'), 'Lào Cai', false)
WebUI.setText(findTestObject('Page_t hng  n vt ngon/textarea_GhiChu'), 'sau trường nguyễn du số nhà 61')
WebUI.delay(2)

// Phí ship miền Bắc = 15000 (OPTIONAL: nếu định dạng khác thì chỉ cảnh báo)
WebUI.verifyElementAttributeValue(findTestObject('Page_t hng  n vt ngon/input_PhiVanChuyen'), 'value', '15000', 5, FailureHandling.STOP_ON_FAILURE)

// Xác nhận đặt hàng
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
WebUI.waitForPageLoad(10)
WebUI.delay(2)

// Kết quả
WebUI.verifyMatch(WebUI.getUrl(), '.*/DonHang/HoanTat.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('Đặt hàng thành công', false, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('DH', true, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)
WebUI.closeBrowser()
