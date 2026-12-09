/*
ID: TC_AD_SP_04 | Upload anh sai dinh dang .txt | Doan loi
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.loginAdmin'()
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Admin/SanPhamTao')
WebUI.waitForPageLoad(10)

TestObject ten = new TestObject('ten').addProperty('id', ConditionType.EQUALS, 'TenSanPham')
TestObject dm = new TestObject('dm').addProperty('id', ConditionType.EQUALS, 'MaDanhMuc')
TestObject up = new TestObject('up').addProperty('name', ConditionType.EQUALS, 'AnhUpload')
TestObject btn = new TestObject('btn').addProperty('xpath', ConditionType.EQUALS, "//button[@type='submit']")

WebUI.setText(ten, 'SP Test Invalid Img')
WebUI.selectOptionByIndex(dm, 1)
CustomKeywords.'vn.doanvat.WebHelpers.setNumberField'('GiaBanText', '25000')
CustomKeywords.'vn.doanvat.WebHelpers.setNumberField'('SoLuongTon', '10')
String invalidFile = new File(RunConfiguration.getProjectDir(), 'Include/resources/test_invalid.txt').getCanonicalPath()
WebUI.uploadFile(up, invalidFile)
WebUI.click(btn)
WebUI.waitForPageLoad(10)
WebUI.verifyTextPresent('Chỉ cho phép ảnh .jpg, .jpeg, .png, .gif, .webp', false, FailureHandling.STOP_ON_FAILURE)
