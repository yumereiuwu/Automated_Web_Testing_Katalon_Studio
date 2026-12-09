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

// Điền thông tin
WebUI.setText(findTestObject('Page_t hng  n vt ngon/input_TenKhachHang'), 'Nguyễn Huy Hoàng')
WebUI.setText(findTestObject('Page_t hng  n vt ngon/input_SoDienThoai'), '0348320822')
WebUI.setText(findTestObject('Page_t hng  n vt ngon/textarea_DiaChiGiao'), 'Thành phố lào cai')
WebUI.setText(findTestObject('Page_t hng  n vt ngon/textarea_GhiChu'), 'sau trường nguyễn du số nhà 61')

// Trang chọn sẵn Hà Nội -> bỏ chọn tỉnh/thành để test đúng "không chọn"
WebUI.executeJavaScript("""
var s = document.getElementsByName('TinhThanh')[0];
s.selectedIndex = -1;
s.value = '';
""", null)
WebUI.delay(2)

// Bỏ kiểm tra của trình duyệt để test đúng logic server
WebUI.executeJavaScript("var f=document.getElementsByName('TinhThanh')[0].form; if(f) f.noValidate=true;", null)

// Xác nhận đặt hàng
WebUI.click(findTestObject('Page_t hng  n vt ngon/button_Xc nhn t hng'))
WebUI.waitForPageLoad(10)
WebUI.delay(2)

// Kết quả: HTML5 validation (required) hoặc server chặn -> form KHÔNG tạo đơn, vẫn ở trang đặt hàng
WebUI.verifyMatch(WebUI.getUrl(), '.*/DonHang/DatHang.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyNotMatch(WebUI.getUrl(), '.*/DonHang/HoanTat.*', true, FailureHandling.STOP_ON_FAILURE)
Boolean tinhInvalid = WebUI.executeJavaScript("var el=document.getElementsByName('TinhThanh')[0]; return el ? !el.checkValidity() : false;", null)
Boolean hasServerErr = WebUI.verifyTextPresent('Chọn tỉnh/thành nhận hàng', false, FailureHandling.OPTIONAL)
assert (tinhInvalid == true || hasServerErr == true)
WebUI.verifyTextNotPresent('Đặt hàng thành công', false, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)
WebUI.closeBrowser()
