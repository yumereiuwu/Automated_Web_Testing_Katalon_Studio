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

WebUI.navigateToUrl('http://localhost:61445/SanPham')

WebUI.waitForPageLoad(10)

WebUI.setText(findTestObject('Page_Trang ch  n vt ngon/input_Tm kim'), 'Snack')

WebUI.sendKeys(findTestObject('Page_Trang ch  n vt ngon/input_Tm kim'), Keys.chord(Keys.ENTER))

WebUI.waitForPageLoad(10)

WebUI.verifyMatch(WebUI.getUrl(), '.*q=Snack.*', true, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('Hiển thị 1–9 của 9 kết quả', false, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('snack khoai tây', false, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('snack vị cua', false, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextNotPresent('Bánh Bông Lan Hura 25g', false, FailureHandling.STOP_ON_FAILURE)

WebUI.closeBrowser()

