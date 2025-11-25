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

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_First Name_first'), 
    'Tester')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Middle Name_middle'), 
    'testre')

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

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Admittance Date_rb'), 
    '09/09/2025')

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Are you a citizen of the USA'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/li_Yes'))

//WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Social Security Number'))
WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Social Security Number_ssn-Wed Sep 24_1df0b7'), 
    '888-88-8888')

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Gender'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/li_Male'))

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Address_addressline1'), 
    'test')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Apartment, Suite, Etc_addressline2'), 
    'test')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_City_city'), 'mumbai')

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_State'))

// Step 1: Create TestObject for the State input
TestObject stateInput = new TestObject('stateInput')

stateInput.addProperty('xpath', ConditionType.EQUALS, '//input[@id=\'state\']')

// Step 2: Click the input field to open dropdown
WebUI.waitForElementClickable(stateInput, 10)

WebUI.click(stateInput)

// Step 3: Wait for dropdown to load
WebUI.delay(1)

// Step 4: Create TestObject for Indiana option
TestObject kentuckyOption = new TestObject('kentuckyOption')

kentuckyOption.addProperty('xpath', ConditionType.EQUALS, '//li[contains(normalize-space(.), \'Kentucky\')]')

// Step 5: Click on Indiana
WebUI.waitForElementVisible(kentuckyOption, 10)

WebUI.click(kentuckyOption)

// Step 6 (Optional): Verify selected value
String selectedValue = WebUI.getAttribute(stateInput, 'value')

WebUI.verifyMatch(selectedValue, 'Kentucky', false)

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

// Income Source
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Income SourceYour income is an importan_f6d6f4'))

scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_No Income Source'))

// Job loss in last 6 months
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/label_Did you lose your job in the last 6 months'))

scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/radio_No_rv'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue'))

WebUI.delay(4)

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/confirmation_Confirm'))

WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue_1'))

WebUI.delay(4)

WebUI.click(findTestObject('mcc/Add Patient/Sign Authorization Form'))

WebUI.executeJavaScript('\nvar c = document.querySelector(\'canvas.sigPad\');\nvar rect = c.getBoundingClientRect();\n\n// Create simulated stroke points\nfunction fireMouseEvent(type, x, y) {\n    var evt = new MouseEvent(type, {\n        clientX: rect.left + x,\n        clientY: rect.top + y,\n        bubbles: true,\n        cancelable: true,\n        view: window\n    });\n    c.dispatchEvent(evt);\n}\n\n// Simulate drawing letter "P"\nfireMouseEvent(\'mousedown\', 20, 20);\nfireMouseEvent(\'mousemove\', 20, 80);\nfireMouseEvent(\'mousemove\', 60, 20);\nfireMouseEvent(\'mousemove\', 60, 50);\nfireMouseEvent(\'mousemove\', 20, 50);\nfireMouseEvent(\'mouseup\', 20, 50);\n',
	null)

// Verify Kentucky AR Form header
TestObject kentuckyFormHeader = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//h2[text()="Kentucky AR Form"]')
WebUI.verifyElementPresent(kentuckyFormHeader, 10)
println("✓ Kentucky AR Form header verified")

// Verify patient name
TestObject patientName = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Tester testre"]')
WebUI.verifyElementPresent(patientName, 10)
println("✓ Patient name 'Tester testre' verified")

WebUI.click(findTestObject('mcc/Add Patient/button_Continue'))

WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/I am ready to upload Documents'))

// Create object
TestObject uploadBtn = new TestObject('uploadBtn')

uploadBtn.addProperty('css', ConditionType.EQUALS, 'label:has(svg[data-testid=\'UploadFileIcon\'])')

// Click
WebUI.click(uploadBtn)

// Make the hidden input visible
WebUI.executeJavaScript('\ndocument.querySelector(\'#file-upload\').removeAttribute(\'hidden\');\ndocument.querySelector(\'#file-upload\').style.display = \'block\';\n',
	null)

// Create TestObject for file input
TestObject fileInput = new TestObject('fileInput')

fileInput.addProperty('css', ConditionType.EQUALS, '#file-upload')

// Upload file
WebUI.uploadFile(fileInput, 'C:/Users/PrasadGhuge_umc6ok9/Downloads/doc/Account_1762785088875.png')

//WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Submit'))
// Wait for the table or page to load
WebUI.waitForPageLoad(10)

WebUI.click(findTestObject('Add Patient Information/Page_MyCareCoverage/button_Submit (1)'))

WebUI.delay(4)

TestObject submitButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="Submit"]')
WebUI.click(submitButton)


try {
    // Scroll to the documents section first
    TestObject documentsSection = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Documents Submitted"]/ancestor::div[contains(@class, "css-1ilpk8r")]')
    WebUI.scrollToElement(documentsSection, 10)
    WebUI.delay(2) // Wait for scroll to complete
    
    // Take screenshot after scrolling
    WebUI.takeScreenshot('After_Scroll_To_Documents_Section')
    
    // Verify Documents Submitted header
    TestObject documentsHeader = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Documents Submitted"]')
    WebUI.verifyElementPresent(documentsHeader, 10)
    println("✓ Documents Submitted header verified")
    
    // Verify Driver's License document
    TestObject driversLicense = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Driver\u2019s License / Photo ID"]')
    WebUI.verifyElementPresent(driversLicense, 10)
    println("✓ Driver's License document verified")
    
    // Verify Authorization Form document
    TestObject authForm = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Authorization Form"]')
    WebUI.verifyElementPresent(authForm, 10)
    println("✓ Authorization Form document verified")
    
    // Take final screenshot after all verifications
    WebUI.takeScreenshot('Document_Submission_Section_Verified')
    
    println("✓ SUCCESS: Document submission section verified with all documents")
    
} catch (Exception e) {
    println("✗ FAILED: " + e.getMessage())
    // Take screenshot on failure
    WebUI.takeScreenshot('Document_Submission_Verification_Failed')
    KeywordUtil.markFailed("Document submission verification failed: " + e.getMessage())
}

def verifyField(String label, String expectedValue) {
	
		TestObject dynamicObj = new TestObject(label)
		dynamicObj.addProperty("xpath", ConditionType.EQUALS,
			"//p[contains(normalize-space(),'" + label + "')]/following-sibling::*[1]")
	
		WebUI.verifyElementText(dynamicObj, expectedValue)
	}
	
	// NAME (Primary Member Name)
	TestObject nameObj = new TestObject("primaryName")
	nameObj.addProperty("xpath", ConditionType.EQUALS,
		"//p[text()='Primary Member']/following-sibling::h3")
	WebUI.verifyElementText(nameObj, "Tester testre")
	verifyField("US Citizen:", "Yes")
	verifyField("State:", "Kentucky")
	verifyField("Submitted:", "Yes")
	println("✓ Document submission section verified and state Verified as Indiana")
WebUI.delay(4)
WebUI.takeScreenshot()

def scrollAndClick(TestObject to, int timeout = 5) {
    WebUI.scrollToElement(to, timeout)

    WebUI.click(to)
}

