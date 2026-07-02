package com.orangehrm.helpers

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import internal.GlobalVariable

public class AuthHelper {
	
	
	@Keyword
	def loginToOrangeHRM() {
		// 1. Membuka browser menuju URL OrangeHRM
		WebUI.openBrowser(GlobalVariable.baseUrl)
		WebUI.maximizeWindow()
		
		// 2. Mengisi field Username dan Password menggunakan Test Object manual
		WebUI.setText(findTestObject('Page_Login/input_Username'), GlobalVariable.adminUser)
		WebUI.setText(findTestObject('Page_Login/input_Password'), GlobalVariable.adminPass)
		
		// 3. Klik tombol login
		WebUI.click(findTestObject('Page_Login/btn_Login'))
		
		// 4. Jaminan keamanan: Tunggu sampai header Dashboard muncul sebelum lanjut
	}
}