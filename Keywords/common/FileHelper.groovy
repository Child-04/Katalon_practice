package common

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class FileHelper {
	
	private static String getDownloadPath() {
		return System.getProperty("user.home") + File.separator + "Downloads"
	}

	@Keyword
	def deleteFileIfExists(String fileName) {
		String filePath = getDownloadPath() + File.separator + fileName
		File file = new File(filePath)
		
		if (file.exists()) {
			file.delete()
		}
	}


	@Keyword
	def verifyFileDownloaded(String fileName, int timeoutSeconds) {
		String filePath = getDownloadPath() + File.separator + fileName
		File file = new File(filePath)
		
		int waitCount = 0
		while (!file.exists() && waitCount < timeoutSeconds) {
			Thread.sleep(1000) 
			waitCount++
		}

		if (file.exists()) {
			if (file.length() > 0) {
				KeywordUtil.markPassed("Download file successfuly: " + fileName)
				return true
			} else {
				KeywordUtil.markFailed("File exists but is empty (0 bytes): " + fileName)
				return false
			}
		} else {
			KeywordUtil.markFailed("The following file was not found " + timeoutSeconds + " second: " + fileName)
			return false
		}
	}
}
