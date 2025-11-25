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

WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.communityURL)

WebUI.maximizeWindow()

WebUI.setText(findTestObject('mcclogin711/Page_MyCareCoverage/input_Username_last'), GlobalVariable.username)

WebUI.setEncryptedText(findTestObject('mcclogin711/Page_MyCareCoverage/input_Password_last'), GlobalVariable.password)
def clickRecaptchaWithJS() {
	try {
		WebUI.executeJavaScript("""
            // Find the checkbox border element
            var checkboxBorder = document.querySelector('.recaptcha-checkbox-border');
            
            if (checkboxBorder) {
                // Click using JavaScript
                checkboxBorder.click();
                return true;
            } else {
                // Alternative: find parent checkbox and click
                var checkbox = document.querySelector('[role=\"checkbox\"][class*=\"recaptcha\"]');
                if (checkbox) {
                    checkbox.click();
                    return true;
                }
                return false;
            }
        """, null)
		
		KeywordUtil.logInfo("reCAPTCHA clicked via JavaScript")
		WebUI.delay(3) // Wait for reCAPTCHA to process
		
		return true
		
	} catch (Exception e) {
		KeywordUtil.logInfo("JavaScript click failed: " + e.getMessage())
		return false
	}
}
//WebUI.click(findTestObject('mcclogin711/Page_MyCareCoverage/div_reCAPTCHA_recaptcha-checkbox-border'))

WebUI.click(findTestObject('mcclogin711/Page_MyCareCoverage/button_Password_MuiButtonBase-root MuiButto_98b74e'))

