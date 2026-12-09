/*
ID: TC_MM_04 | Ban tu dong: mo cong MoMo Sandbox
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

// Ban tu dong: script mo toi cong MoMo, nguoi dung thao tac thanh toan thu cong
CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.createOrderMomo'(24, 1)
WebUI.verifyElementPresent(findTestObject('Page_Cng thanh ton MoMo/a_backButton'), 20, FailureHandling.STOP_ON_FAILURE)
