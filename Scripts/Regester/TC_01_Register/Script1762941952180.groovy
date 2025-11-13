import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import utils.RandomGenerator
import utils.TestDataConfig as Config
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.model.FailureHandling


// 1 Lấy dữ liệu từ file cấu hình + sinh email ngẫu nhiên
String name = Config.DEFAULT_NAME
String email = RandomGenerator.generateRandomEmail(Config.EMAIL_PREFIX, Config.EMAIL_DOMAIN)

// 👉 In ra log để kiểm tra
KeywordUtil.logInfo("Generated Name: " + name)
KeywordUtil.logInfo("Generated Email: " + email)

// 2 Mở trang Signup
WebUI.openBrowser('')
WebUI.navigateToUrl(Config.LOGIN_URL )

// 3 Nhập thông tin Signup
WebUI.setText(findTestObject('Register/input_Name'), name)
WebUI.setText(findTestObject('Register/input_Signup_Email'), email)
WebUI.click(findTestObject('Register/btn_Signup'))

// 4 Verify kết quả
String currentUrl = WebUI.getUrl()
KeywordUtil.logInfo("Current URL after signup: " + currentUrl)
WebUI.verifyMatch(currentUrl, Config.SIGNUP_URL, false, FailureHandling.CONTINUE_ON_FAILURE)

// 5 Đóng trình duyệt
WebUI.closeBrowser()
