import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

class TL_Screenshot {
	@AfterTestCase
	def afterTestCase(TestCaseContext testCaseContext) {
		try {
			if (testCaseContext.getTestCaseStatus() == 'FAILED' || testCaseContext.getTestCaseStatus() == 'ERROR') {
				String id = testCaseContext.getTestCaseId().replaceAll('[^a-zA-Z0-9_-]', '_')
				WebUI.takeScreenshot("Reports/Screenshots/${id}.png")
			}
		} catch (Exception ignored) {
		} finally {
			try { WebUI.closeBrowser() } catch (Exception ignored) {}
		}
	}
}
