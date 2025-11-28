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


'Add product to cart'
CustomKeywords.'component.Products.addProduct'(1)

'Click cart button'
WebUI.click(findTestObject('Home/btn_cart'))

'Verify cart page displayed'
WebUI.verifyElementText(findTestObject('Cart/txt_shoppingCart'), 'Shopping Cart')

'CLick Procedd to checkout'
WebUI.click(findTestObject('Cart/btn_proceedToCheckout'))

'Click Login/Register button'
WebUI.click(findTestObject('Cart/btn_registerOrLogin'))

'Fill all details in Signup and create account'
CustomKeywords.'component.Register.signup'()
CustomKeywords.'component.Register.createAccount'()

"Verify 'ACCOUNT CREATED!' and click 'Continue' button"
WebUI.verifyElementPresent(findTestObject('Account/txt_accountCreated'), 20) // Wait up to 10 seconds
WebUI.takeScreenshot()
WebUI.click(findTestObject('Account/btn_continue'))

"Verify ' Logged in as username' at top"
WebUI.verifyElementText(findTestObject('Home/btn_loggedInAs'), 'Logged in as Auto Tester', FailureHandling.STOP_ON_FAILURE)
WebUI.takeScreenshot()

"Click 'Cart' button"
WebUI.click(findTestObject('Home/btn_cart'))

"Click 'Proceed To Checkout' button"
WebUI.enhancedClick(findTestObject('Cart/btn_proceedToCheckout'))

"Verify Address Details and Review Your Order"
WebUI.verifyElementText(findTestObject('Cart/Checkout/txt_addressDetails'), 'Address Details')
WebUI.verifyElementText(findTestObject('Cart/Checkout/txt_reviewOders'), 'Review Your Order')

"Enter description in comment text area and click 'Place Order'"
WebUI.setText(findTestObject('Cart/Checkout/textarea_mesage'), 'Some comments!!!!!')
WebUI.click(findTestObject('Cart/Checkout/btn_placeOrder'))

" Enter payment details: Name on Card, Card Number, CVC, Expiration date"
CustomKeywords.'component.Products.payment'('Test User', '411111111111', '123', '12', '2025')

"Verify success message 'Your order has been placed successfully!'"
WebUI.verifyElementPresent(findTestObject('Cart/Order/txt_orderPlaced'), 10)

"Click 'Download Invoice' button and verify invoice is downloaded successfully."
WebUI.click(findTestObject('Cart/Order/btn_download'))
CustomKeywords.'common.FileHelper.verifyFileDownloaded'('invoice.txt', 15)

" Click 'Continue' button"
WebUI.click(findTestObject('Cart/Order/btn_continue'))

"Click 'Delete Account' button"
WebUI.click(findTestObject('Home/btn_DeleteAccount'))

"Verify 'ACCOUNT DELETED!' and click 'Continue' button"
WebUI.verifyElementPresent(findTestObject('Home/txt_AccountDeleted'), 10)
WebUI.takeScreenshot()
WebUI.click(findTestObject('Home/btn_continue'))




