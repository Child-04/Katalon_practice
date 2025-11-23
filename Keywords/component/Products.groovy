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
}
