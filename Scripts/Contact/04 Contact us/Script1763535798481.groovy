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
import com.kms.katalon.core.util.KeywordUtil
import utils.TestDataConfig as Config
import utils.ShareData


String filePath = "D:\\Practice\\Data Files\\sample.txt"
String currentUrl = WebUI.getUrl()

'Click Contact us button'
WebUI.waitForElementVisible(findTestObject('Home/btn_contactUs'), 10)
WebUI.click(findTestObject('Home/btn_ContactUs'))

'Verify that GET IN TOUCH is visible'
WebUI.waitForElementVisible(findTestObject('Contact/txt_getInTouch'), 10)
WebUI.verifyElementVisible(findTestObject('Contact/txt_getInTouch'))
WebUI.takeScreenshot()

'fill Name'
WebUI.setText(findTestObject('Contact/input_name'), Config.DEFAULT_NAME)

'fill Email'
WebUI.setText(findTestObject('Contact/input_email'), 'abc@gmail.com')

'fill Subject'
WebUI.setText(findTestObject('Contact/input_subject'), 'Feedback')

'fill Message'
WebUI.setText(findTestObject('Contact/input_message'), 'Comment ABC 12233444 !!!!')

'Upload file'
WebUI.uploadFile(findTestObject('Contact/btn_chooseFile'), filePath)

'Verify file uploaded matching with file upload in UI'
CustomKeywords.'common.Custom.verifyFileUploaded'('sample.txt')

'Click Submit button'
WebUI.click(findTestObject('Contact/btn_Submit'))

'Click OK button'
WebUI.acceptAlert()

'Verify Verify success message "Success! Your details have been submitted successfully." is visible'
CustomKeywords.'common.Custom.verifySuccessMessage'('Contact/txt_submitedSuccessfully')














