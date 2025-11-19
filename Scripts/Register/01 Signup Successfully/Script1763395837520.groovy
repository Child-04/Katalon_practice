import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import utils.RandomGenerator
import utils.TestDataConfig as Config
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.testcase.TestCaseFactory
import utils.ShareData 

String name = Config.DEFAULT_NAME
String password = Config.DEFAULT_PASSWORD
String email = RandomGenerator.generateRandomEmail(Config.EMAIL_DOMAIN)
ShareData.setSavedEmail(email)

KeywordUtil.logInfo("Generated Name: " + name)
KeywordUtil.logInfo("Generated Email: " + email)


'Enter Name in Name field'
WebUI.setText(findTestObject('Register/input_Name'), name)

'Enter Email in Email Address field'
WebUI.setText(findTestObject('Register/input_signup_Email'), email)

//WebUI.callTestCase(
//	TestCaseFactory.findTestCase('Register/03 Login Successfully'),
//	[
//		('email')    : email,
//		('password') : password
//	],
//	FailureHandling.STOP_ON_FAILURE
//)

'Click Signup button'
WebUI.click(findTestObject('Register/btn_signup'))

'Verify nevigate Signup Page'
String currentUrl = WebUI.getUrl()
KeywordUtil.logInfo("Current URL after signup: " + currentUrl)
WebUI.verifyMatch(currentUrl, Config.SIGNUP_URL, false, FailureHandling.CONTINUE_ON_FAILURE)

'Verify that INTER ACCOUNT INFORMATION is visible'
// Find the element for the title 'ENTER ACCOUNT INFORMATION'
WebUI.waitForElementVisible(findTestObject('Account/txt_enterAccountInfo'), 30)
WebUI.verifyElementVisible(findTestObject('Account/txt_enterAccountInfo'))
KeywordUtil.logInfo("Verified 'ENTER ACCOUNT INFORMATION' is visible.")
WebUI.takeScreenshot()

'Select Title (Mr.)'
WebUI.click(findTestObject('Account/rad_mr'))

'Enter Password'
WebUI.setText(findTestObject('Account/input_password'), Config.DEFAULT_PASSWORD)

// Select Date of Birth (Day, Month, Year)
String randomDay = CustomKeywords.'utils.RandomGenerator.getRandomDay'()
String randomMonth = CustomKeywords.'utils.RandomGenerator.getRandomMonth'()
String randomYear = CustomKeywords.'utils.RandomGenerator.getRandomBirthYear'()

WebUI.selectOptionByValue(findTestObject('Account/sl_day'), randomDay, true)
WebUI.selectOptionByValue(findTestObject('Account/sl_month'), randomMonth, true)
WebUI.selectOptionByValue(findTestObject('Account/sl_years'), randomYear, true)

'Select checkbox Sign up for our newsletter!'
WebUI.click(findTestObject('Account/ckb_newsletter'))

'Select checkbox Receive special offers from our partners!'
WebUI.click(findTestObject('Account/ckb_optin'))

'fILL First Name'
WebUI.setText(findTestObject('Account/input_firstname'), Config.FIRST_NAME)

'Fill Last Name'
WebUI.setText(findTestObject('Account/input_lastname'), Config.LAST_NAME)

'Fill Company'
WebUI.setText(findTestObject('Account/input_company'), Config.COMPANY)

'Fill Address 1'
WebUI.setText(findTestObject('Account/input_address1'), Config.ADDRESS1)

'Fill Address 2'
WebUI.setText(findTestObject('Account/input_address2'), Config.ADDRESS2)

'SELECT COUNTRY'
String randomCountry = CustomKeywords.'utils.RandomGenerator.getRandomCountry'()
WebUI.selectOptionByValue(findTestObject('Account/sl_country'), randomCountry, true)

'fILL State'
WebUI.setText(findTestObject('Account/input_state'), Config.STATE)

'Fill City'
WebUI.setText(findTestObject('Account/input_city'), Config.CITY)

'Fill Zipcode'
WebUI.setText(findTestObject('Account/input_zipcode'), Config.ZIPCODE)

'Fill Mobile Number'
WebUI.setText(findTestObject('Account/input_mobilenumber'), Config.MOBILE_NUMBER)

'Click Create Account button'
WebUI.click(findTestObject('Account/btn_create'))

'Verify that ACCOUNT CREATED! is visible'
WebUI.verifyElementPresent(findTestObject('Account/txt_accountCreated'), 20) // Wait up to 10 seconds
KeywordUtil.logInfo("Verified 'ACCOUNT CREATED!' message is visible.")
WebUI.takeScreenshot()

'Click Continue button'
WebUI.click(findTestObject('Account/btn_continue'))

'Verify that Logged in as username is visible'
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
