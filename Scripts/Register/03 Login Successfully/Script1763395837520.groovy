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

import utils.TestDataConfig as Config
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import utils.ShareData

String password = Config.DEFAULT_PASSWORD
String name = Config.DEFAULT_NAME
String email = ShareData.getSavedEmail()

KeywordUtil.logInfo("Login Email: " + email)
KeywordUtil.logInfo("Login Password: " + password)

'Enter Email in Login Email field'
WebUI.setText(findTestObject('Register/input_login_Email'), email )

'Enter Password in Login Password field'
WebUI.setText(findTestObject('Register/input_password'), password)

'Click Login button'
WebUI.click(findTestObject('Register/btn_Login'))

'Verify that Logged in as username is visible'
WebUI.waitForElementVisible(findTestObject('Home/btn_loggedInAs'), 30)
WebUI.verifyElementText(findTestObject('Home/btn_loggedInAs'), 'Logged in as ' + name, FailureHandling.STOP_ON_FAILURE)
KeywordUtil.logInfo("Verified 'Logged in as " + name + "' is visible.")
WebUI.takeScreenshot()

'Click Logout button'
WebUI.click(findTestObject('Home/btn_logout'))


//'Click Delete Account button'
//WebUI.click(findTestObject('Home/btn_DeleteAccount'))
//
//'Verify that ACCOUNT DELETED! is visible'
//WebUI.verifyElementPresent(findTestObject('Home/txt_AccountDeleted'), 10)
//KeywordUtil.logInfo("Verified 'ACCOUNT DELETED!' message is visible.")
//WebUI.takeScreenshot()

//'Click Continue button'
//WebUI.click(findTestObject('Home/btn_continue'))