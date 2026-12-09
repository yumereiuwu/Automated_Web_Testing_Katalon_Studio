/*
ID: TC_KH_UI_01 | Kiem tra Mobile Responsive 375x812: khong tran ngang, menu hamburger, luoi 2 cot
*/
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

WebUI.openBrowser('')
WebUI.setViewPortSize(375, 812)
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/')
WebUI.waitForPageLoad(10)

Boolean noOverflowHome = WebUI.executeJavaScript("return document.documentElement.scrollWidth <= window.innerWidth;", null)
assert noOverflowHome == true

TestObject toggler = new TestObject('toggler').addProperty('xpath', ConditionType.EQUALS, "//button[contains(@class,'navbar-toggler')]")
WebUI.verifyElementVisible(toggler, FailureHandling.STOP_ON_FAILURE)

WebUI.navigateToUrl(GlobalVariable.baseUrl + '/SanPham')
WebUI.waitForPageLoad(10)
Boolean noOverflowShop = WebUI.executeJavaScript("return document.documentElement.scrollWidth <= window.innerWidth;", null)
assert noOverflowShop == true

Number cardWidth = WebUI.executeJavaScript("var el=document.querySelector('[data-product-item=\"1\"]'); return el ? el.getBoundingClientRect().width : 999;", null)
assert cardWidth.doubleValue() <= 200.0

WebUI.closeBrowser()
