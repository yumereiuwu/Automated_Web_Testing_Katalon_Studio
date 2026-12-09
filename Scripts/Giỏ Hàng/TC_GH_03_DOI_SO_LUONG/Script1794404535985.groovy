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

WebUI.navigateToUrl('http://localhost:61445/')

WebUI.click(findTestObject('Page_Trang ch  n vt ngon/a_SN PHM'))

WebUI.click(findTestObject('Page_Trang ch  n vt ngon/a_Tt c sn phm'))

WebUI.click(findTestObject('Page_Sn phm  n vt ngon/img_Bnh danisa 908g'))

WebUI.waitForPageLoad(10)

WebUI.delay(2)

// Thêm vào giỏ với số lượng mặc định (1)
WebUI.click(findTestObject('Page_Bnh danisa 908g  n vt ngon/button_btnThemGio'))

WebUI.waitForPageLoad(10)

WebUI.delay(2)

// Đã ở giỏ hàng, giá sau giảm 270.000
WebUI.navigateToUrl('http://localhost:61445/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('Bánh danisa', false, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('270.000', false, FailureHandling.STOP_ON_FAILURE)

// Đổi số lượng thành 2 rồi bấm Cập nhật
WebUI.setText(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), '2')

WebUI.click(findTestObject('Page_Gi hng  n vt ngon/button_Cp nht'))

WebUI.waitForPageLoad(10)

WebUI.delay(2)

// Vẫn ở giỏ hàng, số lượng là 2, thành tiền = 2 x 270.000
WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementAttributeValue(findTestObject('Page_Gi hng  n vt ngon/input_soLuong'), 'value', '2', 5, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('540.000', false, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextNotPresent('Giỏ hàng đang trống', false, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)

WebUI.closeBrowser()
