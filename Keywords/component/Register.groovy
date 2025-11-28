package component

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
import com.kms.katalon.core.configuration.RunConfiguration
import utils.TestDataConfig as Config
import utils.RandomGenerator
import internal.GlobalVariable

public class Register {

	@Keyword
	def signup() {
		'Enter Name in Name field'
		WebUI.setText(findTestObject('Register/input_Name'), 'Auto Tester')

		'Enter Email in Email Address field'
		WebUI.setText(findTestObject('Register/input_signup_Email'), RandomGenerator.generateRandomEmail(Config.EMAIL_DOMAIN))

		'Click Signup button'
		WebUI.click(findTestObject('Register/btn_signup'))
	}
	
	@Keyword
	def createAccount() {
		'Select Title (Mr.)'
		WebUI.click(findTestObject('Account/rad_mr'))

		'Enter Password'
		WebUI.setText(findTestObject('Account/input_password'), Config.DEFAULT_PASSWORD)

		'Select Date of Birth (Day, Month, Year)'
		WebUI.selectOptionByValue(findTestObject('Account/sl_day'), '5', true)
		WebUI.selectOptionByValue(findTestObject('Account/sl_month'), '6', true)
		WebUI.selectOptionByValue(findTestObject('Account/sl_years'), '2000', true)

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
		WebUI.selectOptionByValue(findTestObject('Account/sl_country'), 'Canada', true)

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
	}
}
