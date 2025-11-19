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

public class TestDataConfig {

	public static final String HOME_URL = 'https://automationexercise.com/'
	public static final String LOGIN_URL = 'https://automationexercise.com/login'
	public static final String SIGNUP_URL = 'https://automationexercise.com/signup'

	public static final String DEFAULT_NAME = 'AutomationUser'
	public static final String DEFAULT_PASSWORD = '123'
	public static final String EMAIL = 'df@mail.com'
	public static final String EMAIL_DOMAIN = '@gmail.com'

	public static final String BIRTH_DAY = '12'
	public static final String BIRTH_MONTH ='5'
	public static final String BIRTH_YEAR ='2005'
	public static final String FIRST_NAME = 'FIRSTNAME'
	public static final String LAST_NAME = 'LASTNAME'
	public static final String COMPANY = 'TMA'
	public static final String ADDRESS1 = '12 abc'
	public static final String ADDRESS2 = '23 ABC'
	public static final String STATE = '123ABC'
	public static final String CITY = 'HCM'
	public static final String ZIPCODE = '123'
	public static final String MOBILE_NUMBER = '123456789'
}
