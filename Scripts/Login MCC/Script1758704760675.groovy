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
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.communityURL)

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Login/input_Username_last'), GlobalVariable.username)

WebUI.setEncryptedText(findTestObject('Object Repository/MCC PA Portal/Login/input_Password_last'), GlobalVariable.password)

// Dynamic iframe
TestObject recaptchaFrame = new TestObject('recaptchaFrame')
recaptchaFrame.addProperty('xpath', ConditionType.EQUALS, "//iframe[contains(@name,'a-') and contains(@src,'recaptcha')]")

WebUI.waitForElementVisible(recaptchaFrame, 10)
WebUI.switchToFrame(recaptchaFrame, 10)

// Dynamic checkbox
TestObject recaptchaCheckbox = new TestObject('recaptchaCheckbox')
recaptchaCheckbox.addProperty('xpath', ConditionType.EQUALS, "//span[@id='recaptcha-anchor']")

WebUI.waitForElementClickable(recaptchaCheckbox, 10)
WebUI.click(recaptchaCheckbox)

// Return to main page
WebUI.switchToDefaultContent()

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Login/button_Login'))

