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

// Income Source
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Income SourceYour income is an importan_f6d6f4'))

scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_No Income Source'))

// Job loss in last 6 months
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/label_Did you lose your job in the last 6 months'))

TestObject yesForLoseJob = new TestObject("yesForLoseJob")
yesForLoseJob.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//label[contains(text(),'Did you lose your job in the last 6 months')]/following::input[@type='radio' and @value='yes'][1]"
)

WebUI.click(yesForLoseJob)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue'))

WebUI.delay(4)

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/confirmation_Confirm'))

WebUI.delay(4)
WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue_1'))

WebUI.delay(4)

TestObject endEmploymentHeader = new TestObject("endEmploymentHeader")
endEmploymentHeader.addProperty("xpath", ConditionType.EQUALS,
	"//h4[normalize-space()='End of employment statement']")

// Scroll to the element
WebUI.scrollToElement(endEmploymentHeader, 10)

// Wait until visible
WebUI.waitForElementVisible(endEmploymentHeader, 10)

// Verify the text
WebUI.verifyElementText(endEmploymentHeader, "End of employment statement")

WebUI.comment("Verified: End of employment statement is displayed")
WebUI.takeScreenshot()

WebUI.click(new TestObject().addProperty("xpath", ConditionType.EQUALS, "//button[contains(.,'Review and Sign')]"))

WebUI.setText(new TestObject().addProperty("id", ConditionType.EQUALS, ":r1m:"), "John")
WebUI.setText(new TestObject().addProperty("id", ConditionType.EQUALS, ":r1n:"), "Doe")
WebUI.setText(new TestObject().addProperty("id", ConditionType.EQUALS, ":r1o:"), "01/02/2024")
WebUI.setText(new TestObject().addProperty("id", ConditionType.EQUALS, ":r1p:"), "Mumbai")
WebUI.setText(new TestObject().addProperty("id", ConditionType.EQUALS, ":r1q:"), "End of employment explanation")
WebUI.setText(new TestObject().addProperty("id", ConditionType.EQUALS, ":r1r:"), "Additional comments here")


WebUI.executeJavaScript('\nvar c = document.querySelector(\'canvas.sigPad\');\nvar rect = c.getBoundingClientRect();\n\n// Create simulated stroke points\nfunction fireMouseEvent(type, x, y) {\n    var evt = new MouseEvent(type, {\n        clientX: rect.left + x,\n        clientY: rect.top + y,\n        bubbles: true,\n        cancelable: true,\n        view: window\n    });\n    c.dispatchEvent(evt);\n}\n\n// Simulate drawing letter "P"\nfireMouseEvent(\'mousedown\', 20, 20);\nfireMouseEvent(\'mousemove\', 20, 80);\nfireMouseEvent(\'mousemove\', 60, 20);\nfireMouseEvent(\'mousemove\', 60, 50);\nfireMouseEvent(\'mousemove\', 20, 50);\nfireMouseEvent(\'mouseup\', 20, 50);\n',
	null)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue'))
WebUI.delay(4)

WebUI.click(new TestObject().addProperty("xpath", ConditionType.EQUALS, "//button[contains(text(),'Submit')]"))

WebUI.delay(4)

TestObject unemploymentLetter = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Unemployment Letter"]')
WebUI.verifyElementPresent(unemploymentLetter, 10)

WebUI.comment('✅ Verified: "Unemployment Letter" message is displayed')
WebUI.takeScreenshot()


def scrollAndClick(TestObject to, int timeout = 5) {
    WebUI.scrollToElement(to, timeout)

    WebUI.click(to)
}

