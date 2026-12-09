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

import com.kms.katalon.core.testobject.ConditionType

def byXpath = { String xp ->
	TestObject to = new TestObject(xp)
	to.addProperty('xpath', ConditionType.EQUALS, xp)
	return to
}

WebUI.openBrowser('')
WebUI.maximizeWindow()

// Thêm 2 sản phẩm khác nhau: id=24 (35.000) và id=27 (40.000)
WebUI.navigateToUrl('http://localhost:61445/GioHang/Them?id=24&sl=1')
WebUI.waitForPageLoad(10)
WebUI.navigateToUrl('http://localhost:61445/GioHang/Them?id=27&sl=1')
WebUI.waitForPageLoad(10)
WebUI.delay(2)

// Kết quả: ở trang giỏ, tổng = 75.000
WebUI.navigateToUrl('http://localhost:61445/GioHang')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/GioHang.*', true, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextPresent('75.000', false, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextNotPresent('Giỏ hàng đang trống', false, FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)
WebUI.closeBrowser()
