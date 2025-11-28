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


'Fill info to signup'
CustomKeywords.'component.Register.signup'()

'Verify nevigate Signup Page'
String currentUrl = WebUI.getUrl()
WebUI.verifyMatch(currentUrl, Config.SIGNUP_URL, false, FailureHandling.CONTINUE_ON_FAILURE)

'Verify that INTER ACCOUNT INFORMATION is visible'
WebUI.waitForElementVisible(findTestObject('Account/txt_enterAccountInfo'), 30)
WebUI.verifyElementVisible(findTestObject('Account/txt_enterAccountInfo'))
KeywordUtil.logInfo("Verified 'ENTER ACCOUNT INFORMATION' is visible.")
WebUI.takeScreenshot()

'Fill details information'
CustomKeywords.'component.Register.createAccount'()

'Verify that ACCOUNT CREATED! is visible'
WebUI.verifyElementPresent(findTestObject('Account/txt_accountCreated'), 20) // Wait up to 10 seconds
WebUI.takeScreenshot()

'Click Continue button'
WebUI.click(findTestObject('Account/btn_continue'))

'Verify that Logged in as username is visible'
WebUI.verifyElementText(findTestObject('Home/btn_loggedInAs'), 'Logged in as ' + name, FailureHandling.STOP_ON_FAILURE)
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
