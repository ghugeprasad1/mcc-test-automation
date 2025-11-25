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

// 🔐 Login first
WebUI.callTestCase(findTestCase('Login MCC'), [:], FailureHandling.STOP_ON_FAILURE)
TestObject patientsMenu = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//span[text()="Patients"]')
WebUI.click(patientsMenu)

try {
	// 1. Click the dropdown button to open the list
	TestObject dropdownButton = new TestObject().addProperty('css', ConditionType.EQUALS, 'button.MuiAutocomplete-popupIndicator')
	
	WebUI.waitForElementPresent(dropdownButton, 10)
	WebUI.waitForElementClickable(dropdownButton, 10)
	WebUI.click(dropdownButton)
	WebUI.delay(2) // Wait for dropdown to open
	
	println("✓ Dropdown opened successfully")
	
	// 2. Select "Reviewed" from the dropdown list
	TestObject progressOption = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="Progress"]')
	WebUI.waitForElementPresent(progressOption, 5)
	WebUI.click(progressOption)
	WebUI.delay(2)
	
	println("✓ 'Progress' option selected from dropdown")
	
} catch (Exception e) {
	println("✗ Failed to select 'Progress' from dropdown: " + e.getMessage())
	WebUI.takeScreenshot()
}

try {
    // Locate the dropdown input field by placeholder only
    TestObject dropdownInput = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//input[@placeholder="Select"]')
    WebUI.waitForElementPresent(dropdownInput, 10)
    println("✓ Dropdown found by placeholder")

    // Rest of your code...
    WebUI.click(dropdownInput)
    WebUI.delay(2)

    TestObject progress = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="Completed"]')
    WebUI.waitForElementPresent(progress, 5)
    WebUI.click(progress)
    WebUI.delay(3)
	TestObject paginationText = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[contains(@class, "MuiTablePagination-displayedRows")]')
	String paginationValue = WebUI.getText(paginationText)
	println("Pagination: " + paginationValue)
    println('✓ Completed Option selected')
    WebUI.takeScreenshot()

    WebUI.click(dropdownInput)
    WebUI.delay(2)

    TestObject Processing = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="Processing"]')
    WebUI.waitForElementPresent(Processing, 5)
    WebUI.click(Processing)
    WebUI.delay(3)
	TestObject paginationText1 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[contains(@class, "MuiTablePagination-displayedRows")]')
	String paginationValue1 = WebUI.getText(paginationText1)
	println("Pagination: " + paginationValue1)
    println('✓ Processing Option  selected')
    WebUI.takeScreenshot()
	
}
catch (Exception e) {
    println('✗ Failed: ' + e.getMessage())
    WebUI.takeScreenshot()
}