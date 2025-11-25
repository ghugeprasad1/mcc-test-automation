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
import org.openqa.selenium.WebElement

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
	TestObject emailssnOption = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="Email"]')
	WebUI.waitForElementPresent(emailssnOption, 5)
	WebUI.click(emailssnOption)
	WebUI.delay(2)
	
	println("✓ 'Email' option selected from dropdown")
	
} catch (Exception e) {
	println("✗ Failed to select 'Email' from dropdown: " + e.getMessage())
	WebUI.takeScreenshot()
}

try {
    // Locate the dropdown input field by placeholder only
TestObject searchBox = new TestObject("dynamicSearchBox")
searchBox.addProperty("xpath", ConditionType.EQUALS, "//input[@placeholder='Search']")

WebUI.waitForElementVisible(searchBox, 10)
WebUI.setText(searchBox, "Test.test@gmail.com")
    WebUI.delay(3)
	TestObject paginationText = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[contains(@class, "MuiTablePagination-displayedRows")]')
	String paginationValue = WebUI.getText(paginationText)
	println("Pagination: " + paginationValue)
TestObject emailCell = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//div[@data-field="email" and text()="Test.test@gmail.com"]')
WebUI.verifyElementPresent(emailCell, 10)
WebUI.takeScreenshot()

// Clear the search field using keyboard shortcuts
WebUI.sendKeys(searchBox, Keys.chord(Keys.CONTROL, 'a'))
WebUI.sendKeys(searchBox, Keys.chord(Keys.DELETE))
WebUI.waitForElementVisible(searchBox, 10)
WebUI.setText(searchBox, "EmailTemplateTest1@yopmail.com")
	WebUI.delay(3)
TestObject emailCell1 = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//div[@data-field="email" and text()="EmailTemplateTest1@yopmail.com"]')
WebUI.verifyElementNotPresent(emailCell1, 10)

    WebUI.takeScreenshot()
}
catch (Exception e) {
    println('✗ Failed: ' + e.getMessage())
    WebUI.takeScreenshot()
}