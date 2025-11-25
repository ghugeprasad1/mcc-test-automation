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

WebUI.callTestCase(findTestCase('Test Cases/Verify Add Patient Information 1/Verify Add Patient Information'), [:], FailureHandling.STOP_ON_FAILURE)
TestObject patientsBtn = new TestObject("patients_button")
patientsBtn.addProperty("xpath", ConditionType.EQUALS, "//span[text()='Patients']/ancestor::div[@role='button']")

WebUI.waitForElementClickable(patientsBtn, 10)
WebUI.click(patientsBtn)

TestObject searchBox = new TestObject("dynamicSearchBox")
searchBox.addProperty("xpath", ConditionType.EQUALS, "//input[@placeholder='Search']")

WebUI.waitForElementVisible(searchBox, 10)
WebUI.setText(searchBox, "testre")

TestObject reviewedCell = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//div[@data-field="reviewed" and text()="No"]')
WebUI.verifyElementPresent(reviewedCell, 10)

TestObject moreButton = new TestObject("dynamicMoreButton")
moreButton.addProperty("xpath", ConditionType.EQUALS, "//button[@aria-label='more']")

WebUI.waitForElementClickable(moreButton, 10)
WebUI.click(moreButton)

TestObject markReviewedItem = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="Mark Reviewed"]')
WebUI.click(markReviewedItem)

TestObject yesButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Yes"]')
WebUI.click(yesButton)

TestObject reviewedCellyes = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//div[@data-field="reviewed" and text()="Yes"]')
WebUI.verifyElementPresent(reviewedCellyes, 10)
WebUI.takeScreenshot()

