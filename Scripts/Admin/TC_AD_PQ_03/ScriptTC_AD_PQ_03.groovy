/*
ID: TC_AD_PQ_03 | Admin logout roi quay lai /Admin | Doan loi | Redirect Login
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.loginAdmin'()
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Account/Logout')
WebUI.waitForPageLoad(10)
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Admin')
WebUI.waitForPageLoad(10)
WebUI.verifyMatch(WebUI.getUrl(), '.*/Account/Login.*', true, FailureHandling.STOP_ON_FAILURE)
