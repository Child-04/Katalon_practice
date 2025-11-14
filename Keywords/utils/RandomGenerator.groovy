package utils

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
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable
import java.text.SimpleDateFormat
import java.util.Date


public class RandomGenerator {

	@Keyword
	def static String generateRandomEmail(String prefix, String domain) {
		String timestamp = new SimpleDateFormat("ddHH").format(new Date())
		return prefix + "_" + timestamp + domain
	}

	/**
	 * Trả về một ngày ngẫu nhiên (1-28)
	 */
	@Keyword
	def static String getRandomDay() {
		Random random = new Random()
		return String.valueOf(random.nextInt(28) + 1) // Chọn từ 1 đến 28
	}

	/**
	 * Trả về một tháng ngẫu nhiên (1-12)
	 */
	@Keyword
	def static String getRandomMonth() {
		Random random = new Random()
		// nextInt(12) tạo số từ 0 đến 11, cộng 1 để ra 1 đến 12
		return String.valueOf(random.nextInt(12) + 1)
	}

	/**
	 * Trả về một năm ngẫu nhiên trong khoảng 1900 đến 2021
	 */
	@Keyword
	def static String getRandomBirthYear() {
		int minYear = 1900
		int maxYear = 2021

		Random random = new Random()

		int range = maxYear - minYear + 1

		int randomYear = random.nextInt(range) + minYear

		return String.valueOf(randomYear)
	}

	/**
	 * Trả về một tên quốc gia ngẫu nhiên (dựa trên các giá trị trong dropdown của website)
	 */
	@Keyword
	def static String getRandomCountry() {
		String[] countries = [
			'United States',
			'India',
			'Canada',
			'Australia',
			'New Zealand',
			'Israel',
			'Singapore'
		]
		Random random = new Random()
		return countries[random.nextInt(countries.length)]
	}
}
