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
import com.kms.katalon.core.testobject.ConditionType as ConditionType

WebUI.openBrowser('')

WebUI.navigateToUrl('https://community-dev.revone.io/mcc_intake/?path=sign_in')

// Dynamic iframe
TestObject recaptchaFrame = new TestObject('recaptchaFrame')

recaptchaFrame.addProperty('xpath', ConditionType.EQUALS, '//iframe[contains(@name,\'a-\') and contains(@src,\'recaptcha\')]')

WebUI.waitForElementVisible(recaptchaFrame, 10)

WebUI.switchToFrame(recaptchaFrame, 10)

// Dynamic checkbox
TestObject recaptchaCheckbox = new TestObject('recaptchaCheckbox')

recaptchaCheckbox.addProperty('xpath', ConditionType.EQUALS, '//span[@id=\'recaptcha-anchor\']')

WebUI.waitForElementClickable(recaptchaCheckbox, 10)

WebUI.click(recaptchaCheckbox)

// Return to main page
WebUI.switchToDefaultContent()

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_First Name_first'), 'Tester')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Middle Name_middle'), 'testre')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Username_last'), 'testre')

TestObject inputField = findTestObject('MCC Portal/Add Patient/input_Date of Birth_r8')

CustomKeywords.'com.utilities.Helper.fillTheDateField'(inputField)

WebUI.delay(4)

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Mobile Number_IMaskInput-Wed Sep 24 2_b2f579'), '(999) 999-9999')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Email_email'), 'Test.test@gmail.com')

// Step 1: Click the "Are you a citizen" input box
TestObject citizenInput = new TestObject('citizenInput')

citizenInput.addProperty('xpath', ConditionType.EQUALS, '//input[@id=\'citizen\']')

WebUI.waitForElementClickable(citizenInput, 10)

WebUI.click(citizenInput)

// Step 2: Wait for the dropdown to appear
TestObject yesOption = new TestObject('yesOption')

yesOption.addProperty('xpath', ConditionType.EQUALS, '//li[normalize-space()=\'Yes\']')

WebUI.waitForElementVisible(yesOption, 10)

// Step 3: Click "Yes"
WebUI.click(yesOption)

WebUI.setText(findTestObject('mcc/Page_MyCareCoverage - Patient Information/ssn intake'), '888-88-8888')

WebUI.click(findTestObject('MCC Portal/Add Patient/div_Gender'))

WebUI.click(findTestObject('MCC Portal/Add Patient/li_Male'))

TestObject pregnantQuestion = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//label[text()="Are you currently pregnant?"]')
WebUI.verifyElementNotPresent(pregnantQuestion, 10)

def scrollAndClick(TestObject to, int timeout = 5) {
    WebUI.scrollToElement(to, timeout)

    WebUI.click(to)
}

def selectNoByQuestion(String labelId) {
    TestObject noOption = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//div[@aria-labelledby='$labelId']//span[text()='No']")

    WebUI.click(noOption)

    WebUI.delay(1)
}

