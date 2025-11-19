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
import common.Custom.VerifyMessage


String email = ShareData.getSavedEmail()
String filePath = "D:\\Practice\\Data Files\\sample.txt"
String currentUrl = WebUI.getUrl()

'Click Contact us button'
WebUI.click(findTestObject('Home/btn_ContactUs'))

'Verify that GET IN TOUCH is visible'
WebUI.waitForElementVisible(findTestObject('Contact/txt_GetInTouch'), 30)
WebUI.verifyElementVisible(findTestObject('Contact/txt_GetInTouch'))
KeywordUtil.logInfo("Verified 'GET IN TOUCH' is visible.")
WebUI.takeScreenshot()

'fILL Name'
WebUI.setText(findTestObject('Contact/input_Name'), Config.DEFAULT_NAME)

'fILL Email'
WebUI.setText(findTestObject('Contact/input_firstname'), email)

'fILL Subject'
WebUI.setText(findTestObject('Contact/input_firstname'), 'Feedback')

'fILL Message'
WebUI.setText(findTestObject('Contact/input_firstname'), 'Comment ABC 12233444 !!!!')

'Upload file'
WebUI.sendKeys(findTestObject('Contact/btn_chooseFile'), filePath)

'Click Submit button'
WebUI.click(findTestObject('Contact/btn_Submit'))

'CLick OK button'
WebUI.waitForAlert(30)
WebUI.acceptAlert()

'Verify Verify success message "Success! Your details have been submitted successfully." is visible'
CustomKeywords.'common.Custom.verifySuccessMessage'('Contact/txt_submitedSuccessfully')

'Click Home button'
WebUI.click(findTestObject('Home/btn_home'))

'verify that landed to home page successfully'
// Gọi custom keyword verify URL
CustomKeywords.'common.Custom.verifyHomePageUrl'()












