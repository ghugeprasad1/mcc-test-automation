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

// Helper method
WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Add Patient'))

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_First Name_first'), 'Tester')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Middle Name_middle'), 'testre')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Username_last'), 'testre')

//TestObject inputField = WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Date of Birth'))
//WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Date of Birth_r8'), '09/08/1990')
TestObject inputField = findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Date of Birth_r8')

CustomKeywords.'com.utilities.Helper.fillTheDateField'(inputField)

WebUI.delay(4)

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Mobile Number_IMaskInput-Wed Sep 24 2_b2f579'), 
    '(999) 999-9999')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Email_email'), 'Test.test@gmail.com')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Hospital Account Record_hospital_acc_record'), 
    '2276387123')

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Admittance Date'))

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Admittance Date_rb'), '09/09/2025')

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Are you a citizen of the USA'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/li_Yes'))

TestObject ssnField = new TestObject("dynamicSSN")
ssnField.addProperty("xpath", ConditionType.EQUALS, "//input[contains(@name,'ssn-')]")

WebUI.setText(ssnField, "888-88-8888")

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Gender'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/li_Male'))

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Address_addressline1'), 
    'test')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Apartment, Suite, Etc_addressline2'), 
    'test')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_City_city'), 'mumbai')

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_State'))

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_State_state'), 'illinois')

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/li_Illinois'))

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Zip Code_zip'), '88888')

// Health Insurance
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/label_Do you currently have health insuranc_53ac67'))

scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Yes_rm'))

// Accident related
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/label_Does this visit relate to an accident'))

scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Yes_rn'))

// Incarcerated
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/label_Are you currently incarcerated'))

scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Yes_ro'))

// Foster care
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/label_Were you ever in foster care'))

scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Yes_rp'))

// Last 60 days / upcoming 6 months
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/label_In the last 60 days or the upcoming 6_5b7b04'))

scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Yes_rq'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Income SourceYour income is an importan_f6d6f4'))

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Add Income Source'))

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/div_What is your source of Income'))

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/li_Alimony'), FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/estimatedIncomeInput'), '44')

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/label_Weekly'))

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/save'))

WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue'))

WebUI.delay(4)

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/confirmation_Confirm'))

WebUI.delay(4)
WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue_1'))

WebUI.delay(4)

WebUI.click(findTestObject('Add Patient Information/Page_MyCareCoverage/button_Submit (1)'))

WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Submitted Information'))

WebUI.comment('🔹 Verifying that the Income Source grid is visible after adding an income source')

// Create dynamic TestObject for the DataGrid container
TestObject incomeGrid = new TestObject('Income_Grid')

incomeGrid.addProperty('xpath', ConditionType.EQUALS, '//div[contains(@class,\'MuiDataGrid-root\') and .//div[contains(text(),\'Income Source\')]]')

// Scroll to the grid first
WebUI.scrollToElement(incomeGrid, 5)

// Wait for grid to appear
WebUI.waitForElementVisible(incomeGrid, 10)

// Verify grid presence
WebUI.verifyElementPresent(incomeGrid, 5)

// Log success
WebUI.comment('✅ Verified: Income Source grid is displayed successfully after adding an income source')

WebUI.delay(4)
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
	WebUI.delay(4)
	
/*	TestObject nextBtn = new TestObject('next_button')
	nextBtn.addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Next']")
	
	WebUI.waitForElementClickable(nextBtn, 10)
	WebUI.click(nextBtn)
	
	
	TestObject submitBtn = new TestObject('submit_button')
	submitBtn.addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Submit']")
	
	WebUI.waitForElementClickable(submitBtn, 10)
	WebUI.click(submitBtn)
	*/
	WebUI.comment('🔹 Verifying that the Income Source grid is visible after adding an income source')
	
	incomeGrid.addProperty('xpath', ConditionType.EQUALS, '//div[contains(@class,\'MuiDataGrid-root\') and .//div[contains(text(),\'Income Source\')]]')
	
	// Scroll to the grid first
	WebUI.scrollToElement(incomeGrid, 5)
	
	// Wait for grid to appear
	WebUI.waitForElementVisible(incomeGrid, 10)
	
	// Verify grid presence
	WebUI.verifyElementPresent(incomeGrid, 5)
	
	// Log success
	WebUI.comment('✅ Verified: Income Source grid is displayed successfully after adding an income source')
	
def scrollAndClick(TestObject to, int timeout = 5) {
    WebUI.scrollToElement(to, timeout)

    WebUI.click(to)
}

