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
	TestObject arsignOption = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="AR Signed"]')
	WebUI.waitForElementPresent(arsignOption, 5)
	WebUI.click(arsignOption)
	WebUI.delay(2)
	
	println("✓ 'AR Signed' option selected from dropdown")
	
} catch (Exception e) {
	println("✗ Failed to select 'AR Signed' from dropdown: " + e.getMessage())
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

    TestObject arsignOption0 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="0"]')
    WebUI.waitForElementPresent(arsignOption0, 5)
    WebUI.click(arsignOption0)
    WebUI.delay(3)
	TestObject paginationText = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[contains(@class, "MuiTablePagination-displayedRows")]')
	String paginationValue = WebUI.getText(paginationText)
	println("Pagination: " + paginationValue)
    println('✓ AR Signed 0 Option selected')
    WebUI.takeScreenshot()

    WebUI.click(dropdownInput)
    WebUI.delay(2)

    TestObject arsignOption1 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="1"]')
    WebUI.waitForElementPresent(arsignOption1, 5)
    WebUI.click(arsignOption1)
    WebUI.delay(3)
	TestObject paginationText1 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[contains(@class, "MuiTablePagination-displayedRows")]')
	String paginationValue1 = WebUI.getText(paginationText1)
	println("Pagination: " + paginationValue1)
    println('✓ arsignOption 1 Option  selected')
    WebUI.takeScreenshot()
	
	WebUI.click(dropdownInput)
	WebUI.delay(2)

	TestObject arsignOption2 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="2"]')
	WebUI.waitForElementPresent(arsignOption2, 5)
	WebUI.click(arsignOption2)
	WebUI.delay(3)
	TestObject paginationText2 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[contains(@class, "MuiTablePagination-displayedRows")]')
	String paginationValue2 = WebUI.getText(paginationText2)
	println("Pagination: " + paginationValue2)
	println('✓ arsignOption 2 Option  selected')
	WebUI.takeScreenshot()
	
	WebUI.click(dropdownInput)
	WebUI.delay(2)

	TestObject arsignOption3 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="3"]')
	WebUI.waitForElementPresent(arsignOption3, 5)
	WebUI.click(arsignOption3)
	WebUI.delay(3)
	TestObject paginationText3 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[contains(@class, "MuiTablePagination-displayedRows")]')
	String paginationValue3 = WebUI.getText(paginationText3)
	println("Pagination: " + paginationValue3)
	println('✓ arsignOption 3 Option selected')
	WebUI.takeScreenshot()
}
catch (Exception e) {
    println('✗ Failed: ' + e.getMessage())
    WebUI.takeScreenshot()
}