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
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.kms.katalon.core.testobject.ConditionType
import internal.GlobalVariable
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory

public class Custom {

	@Keyword
	def verifySuccessMessage(String testObjectId) {
		String expectedMessage = "Success! Your details have been submitted successfully."

		WebUI.verifyElementText(findTestObject(testObjectId), expectedMessage)
	}

	@Keyword
	def verifyHomePageUrl() {
		
		String expectedUrl = "https://automationexercise.com/"
		String currentUrl = WebUI.getUrl()
		WebUI.verifyMatch(currentUrl, expectedUrl, false)
	}

	@Keyword
	def verifyProductDetail(String productName, String category, String price,
			String availability, String condition, String brand) {

		// Verify product name
		WebUI.verifyElementText(findTestObject('ProductDetail/txt_name', ['name': productName]), productName)

		// Verify category
		String actualCategory = WebUI.getText(findTestObject('ProductDetail/txt_category'))
		WebUI.verifyMatch(actualCategory.trim(), "Category: ${category}", false)

		// Verify price
		WebUI.verifyElementText(findTestObject('ProductDetail/txt_price', ['price': price]), price)

		// Verify availability
		String actualAvailability = WebUI.getText(findTestObject('ProductDetail/txt_availability'))
		WebUI.verifyMatch(actualAvailability.trim(), "Availability: ${availability}", false)

		// Verify condition
		String actualCondition = WebUI.getText(findTestObject('ProductDetail/txt_condition'))
		WebUI.verifyMatch(actualCondition.trim(), "Condition: ${condition}", false)

		// Verify brand
		String fullText = WebUI.getText(findTestObject('ProductDetail/txt_brand')).trim()
		String actualBrand = fullText.replace('Brand:', '').trim()
		WebUI.verifyMatch(actualBrand, brand, false)
	}


	@Keyword
	def verifySearchResults(String keyword, List<String> expectedProductNames) {

		WebUI.verifyElementPresent(findTestObject('Products/product_list'), 10)

		List<WebElement> productElements = WebUI.findWebElements(findTestObject('Products/product_list'), 10)

		List<String> actualNames = []
		for (WebElement el : productElements) {
			actualNames.add(el.getText())
		}

		for (String expectedName : expectedProductNames) {
			WebUI.verifyMatch(actualNames.join(','), '.*' + expectedName + '.*', true)
		}
	}
	
	@Keyword
	def verifyFileUploaded(String expectedFileName) {
		WebDriver driver = DriverFactory.getWebDriver()

		// Tìm input file theo name="upload_file"
		WebElement fileInput = driver.findElement(By.name("upload_file"))

		// Lấy giá trị của input sau khi upload
		String uploadedValue = fileInput.getAttribute("value")

		// Trình duyệt thường trả về "C:\fakepath\filename.ext"
		String actualFileName = uploadedValue.substring(uploadedValue.lastIndexOf("\\") + 1)

		// So sánh với tên mong đợi
		if (actualFileName.equalsIgnoreCase(expectedFileName)) {
			WebUI.comment("File đã được upload đúng: " + actualFileName)
		} else {
			WebUI.comment("File upload sai. Mong đợi: " + expectedFileName + " | Thực tế: " + actualFileName)
			assert false
		}
	}
}
