package component

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI


public class Products {

	@Keyword
	def getAllProducts() {
		List<WebElement> products = WebUI.findWebElements(findTestObject('Products/product_items'), 10)
		WebUI.comment("Total of products: " + products.size())
		return products
	}

	@Keyword
	def hoverProductByIndex(int index) {
		TestObject productObj = findTestObject('Products/product', ['Id': index])
		WebUI.scrollToElement(productObj, 10)

		WebUI.mouseOver(productObj)
	}

	@Keyword navigateProductPage() {
		'Verify button products visible'
		WebUI.verifyElementVisible(findTestObject('Home/btn_products'))

		'Click Products'
		//WebUI.waitForElementVisible(findTestObject('Home/btn_products'), 10)
		WebUI.click(findTestObject('Home/btn_products'))

		'Verify user is navigated to ALL PRODUCTS page successfully'
		WebUI.verifyMatch(WebUI.getUrl(), 'https://automationexercise.com/products', false)
	}

	@Keyword
	def viewProduct(int index) {
		'Scroll to Product'
		WebUI.scrollToElement(findTestObject('Products/btn_viewProduct', ['Id' : index]), 5)

		'Click on View Product of the first product'
		WebUI.click(findTestObject('Products/btn_viewProduct', ['Id' : index]))
	}

	@Keyword
	def addProduct(int index) {
		'Scroll to Product'
		WebUI.scrollToElement(findTestObject('Products/product', ['Id' : index]), 20)
		'Click add to cart'
		WebUI.enhancedClick(findTestObject('Products/btn_addToCart', ['Id' : index]))
		WebUI.delay(5)
		'Click Continue Shopping'
		WebUI.click(findTestObject('Products/btn_continueShopping'))
	}
	
	@Keyword
	def payment(String name, String cardNum, String cvc, String mm, String yyyy) {
		
		WebUI.verifyElementText(findTestObject('Cart/Checkout/txt_reviewOders'), 'Review Your Order')
		'Fill name on cart'
		WebUI.setText(findTestObject('Object Repository/Cart/Order/input_nameOnCart'), name)
		'Fill card number'
		WebUI.setText(findTestObject('Object Repository/Cart/Order/input_cardNumber'), cardNum)
		'Fill cvc'
		WebUI.setText(findTestObject('Object Repository/Cart/Order/input_cvc'), cvc)
		'Fill exoiry month'
		WebUI.setText(findTestObject('Object Repository/Cart/Order/input_expiryMonth'), mm)
		'Fill expiry year'
		WebUI.setText(findTestObject('Object Repository/Cart/Order/input_expiryYear'), yyyy)
		'click Pay and Confirm Order button'
		WebUI.click(findTestObject('Object Repository/Cart/Order/btn_submit'))
	}
}
