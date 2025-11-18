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


TestObject nameField = findTestObject('Register/input_Name')
TestObject emailField = findTestObject('Register/input_Signup_Email')
TestObject signupButton = findTestObject('Register/btn_Signup')

KeywordUtil.logInfo("Clearing Name and Email fields...")
WebUI.setText(nameField, "")
WebUI.setText(emailField, "")

'Click Signup button'
KeywordUtil.logInfo("Clicking Signup button...")
WebUI.click(signupButton)

// Get validation message from Name field
String msg = WebUI.getAttribute(emailField, 'validationMessage')
KeywordUtil.logInfo("Validation message received: " + msg)

'Verify system show nofication message'
WebUI.verifyMatch(
	msg,
	'Please fill out this field.',
	false,
	FailureHandling.CONTINUE_ON_FAILURE
)
