import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'vn.doanvat.WebHelpers.openAndGo'('/Vnpay/Return?vnp_TxnRef=DH_FAKE&vnp_ResponseCode=00')
WebUI.verifyTextNotPresent('thanh toán thành công', false, FailureHandling.STOP_ON_FAILURE)
WebUI.closeBrowser()
