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

// Trang chi tiết: đúng sản phẩm
WebUI.verifyTextPresent('Bánh danisa', false, FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Page_Bnh danisa 908g  n vt ngon/button_btnThemGio'))

WebUI.waitForPageLoad(10)

WebUI.delay(2)

// Đã chuyển sang giỏ hàng
WebUI.navigateToUrl('http://localhost:61445/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('Bánh danisa', false, FailureHandling.STOP_ON_FAILURE)

// Giá sau giảm 10% (300.000 -> 270.000) ở cột Đơn giá (td[2])
String donGiaText = WebUI.getText(new com.kms.katalon.core.testobject.TestObject('donGia').addProperty('xpath', com.kms.katalon.core.testobject.ConditionType.EQUALS, "//table[contains(@class,'cart-table')]//tbody/tr[1]/td[2]"))
assert donGiaText.contains('270.000')

WebUI.verifyTextNotPresent('Giỏ hàng đang trống', false, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)

WebUI.closeBrowser()
