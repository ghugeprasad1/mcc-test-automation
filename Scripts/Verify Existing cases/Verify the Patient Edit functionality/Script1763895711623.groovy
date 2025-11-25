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

WebUI.callTestCase(findTestCase('Login MCC'), [:], FailureHandling.STOP_ON_FAILURE)

TestObject patientsBtn = new TestObject("patients_button")
patientsBtn.addProperty("xpath", ConditionType.EQUALS, "//span[text()='Patients']/ancestor::div[@role='button']")

WebUI.waitForElementClickable(patientsBtn, 10)
WebUI.click(patientsBtn)

TestObject searchBox = new TestObject("dynamicSearchBox")
searchBox.addProperty("xpath", ConditionType.EQUALS, "//input[@placeholder='Search']")

WebUI.waitForElementVisible(searchBox, 10)
WebUI.setText(searchBox, "testre")

TestObject moreButton = new TestObject("dynamicMoreButton")
moreButton.addProperty("xpath", ConditionType.EQUALS, "//button[@aria-label='more']")

WebUI.waitForElementClickable(moreButton, 10)
WebUI.click(moreButton)

TestObject editMenu = new TestObject("dynamicEditMenu")
editMenu.addProperty("xpath", ConditionType.EQUALS, "//li[contains(., 'Edit')]")

WebUI.waitForElementClickable(editMenu, 10)
WebUI.click(editMenu)


// Step 2: Get all open tabs

	WebUI.switchToWindowIndex(1)

TestObject backButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Back"]')
WebUI.executeJavaScript("arguments[0].click();", Arrays.asList(WebUI.findWebElement(backButton)))
WebUI.delay(4)
TestObject backButton1 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Back" and contains(@class, "css-7ysfn7")]')
WebUI.click(backButton1)
WebUI.delay(4)
TestObject backButton2 = new TestObject().addProperty('css', ConditionType.EQUALS, 'button.css-7ysfn7')
WebUI.click(backButton2)
WebUI.delay(4)
TestObject toggleButton = new TestObject().addProperty('css', ConditionType.EQUALS, 'input.PrivateSwitchBase-input')
WebUI.click(toggleButton)
WebUI.delay(4)
TestObject gotItButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Got It"]')
WebUI.click(gotItButton)

TestObject middleField = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//input[@id="middle"]')
WebUI.setText(middleField, "testM")
WebUI.delay(2)
WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Mobile Number_IMaskInput-Wed Sep 24 2_b2f579'),
	'(999) 999-9997')
TestObject saveContinueButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Save and Continue"]')
WebUI.click(saveContinueButton)
WebUI.delay(2)
TestObject saveChangesButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Save Changes"]')
WebUI.click(saveChangesButton)
WebUI.delay(2)
//TestObject saveContinueButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Save and Continue"]')
WebUI.click(saveContinueButton)
//TestObject saveChangesButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Save Changes"]')
WebUI.delay(2)
WebUI.click(saveChangesButton)
WebUI.delay(2)
WebUI.click(saveContinueButton)
WebUI.delay(2)
//TestObject saveChangesButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Save Changes"]')
WebUI.click(saveChangesButton)
WebUI.delay(2)
WebUI.click(saveContinueButton)
WebUI.delay(2)
//TestObject saveChangesButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Save Changes"]')
WebUI.click(saveChangesButton)