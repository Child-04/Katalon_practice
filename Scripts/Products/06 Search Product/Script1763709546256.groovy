import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.WebElement


'Verify products visible'
WebUI.verifyElementVisible(findTestObject('Home/btn_products'))

'Click Products'
//WebUI.waitForElementVisible(findTestObject('Home/btn_products'), 10)
WebUI.click(findTestObject('Home/btn_products'))

'Verify user is navigated to ALL PRODUCTS page successfully'
WebUI.verifyMatch(WebUI.getUrl(), 'https://automationexercise.com/products', false)
WebUI.scrollToElement(findTestObject('Products/btn_viewProduct', ['Id' : '1']), 5)
List<WebElement> products = CustomKeywords.'component.Products.getAllProducts'()

'Enter name product'
WebUI.setText(findTestObject('Products/input_search'), 'blue')

'Click button search'
WebUI.click(findTestObject('Products/btn_search'))

CustomKeywords.'common.Custom.verifySearchResults'(
	'blue',
	['Blue Top', 'Sleeves Top and Short - Blue & Pink', 'Blue Cotton Indie Mickey Dress']
)
