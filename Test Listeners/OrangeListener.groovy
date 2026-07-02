import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.AfterTestSuite
import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

class OrangeHRMListener {
	
	@BeforeTestCase
	def sampleBeforeTestCase(TestCaseContext testCaseContext) {
		// awal testing
		println "========================================================="
		println "Start Testing: " + testCaseContext.getTestCaseId()
		println "========================================================="
	}

	@AfterTestCase
	def sampleAfterTestCase(TestCaseContext testCaseContext) {
		// Ambil screenshot saat fail
		if (testCaseContext.getTestCaseStatus() == 'FAILED') {
			println "Test Failed! Sedang mengambil screenshot..."
			
			// Membuat nama file screenshot berdasarkan nama Test Case-nya
			String cleanName = testCaseContext.getTestCaseId().replace("/", "_")
			WebUI.takeScreenshot("Reports/Screenshots/FAILED_" + cleanName + ".png")
		}
	}

	@AfterTestSuite
	def sampleAfterTestSuite(TestSuiteContext testSuiteContext) {
		// Menutup browser saat test suite selesai
		println "🧹 Clear session... Close all browser."
		WebUI.closeBrowser()
	}
}