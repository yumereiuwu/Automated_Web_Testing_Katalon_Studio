/*
ID: TC_AD_SP_08 | Thêm sản phẩm với Giá bán âm (-1000)
Ky thuat: Phân tích giá trị biên
Ky vong (CAN XAC NHAN): Không cho lưu giá âm, hiển thị lỗi có kiểm soát, không phải trang lỗi 500
*/
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/')
CustomKeywords.'vn.doanvat.WebHelpers.loginAdmin'()
WebUI.navigateToUrl(GlobalVariable.baseUrl + '/Admin/SanPhamTao')
WebUI.waitForPageLoad(10)

WebUI.setText(new TestObject('t').addProperty('id', ConditionType.EQUALS, 'TenSanPham'), 'SP Gia Am')
WebUI.selectOptionByIndex(new TestObject('dm').addProperty('id', ConditionType.EQUALS, 'MaDanhMuc'), 1)
CustomKeywords.'vn.doanvat.WebHelpers.setNumberField'('GiaBan', '-1000')
String actualGiaBan = WebUI.executeJavaScript("return document.getElementById('GiaBan').value;", null)
WebUI.verifyMatch(actualGiaBan, '-1000', false, FailureHandling.STOP_ON_FAILURE)
WebUI.click(new TestObject('b').addProperty('xpath', ConditionType.EQUALS, "//button[@type='submit']"))
WebUI.waitForPageLoad(10)

WebUI.verifyTextNotPresent('Server Error', false, FailureHandling.STOP_ON_FAILURE)
WebUI.verifyTextNotPresent('Đã thêm sản phẩm.', false, FailureHandling.STOP_ON_FAILURE)
