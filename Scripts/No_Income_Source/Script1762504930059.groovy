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
WebUI.click(findTestObject('MCC Portal/Menu/div_Add Patient'))

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_First Name_first'), 'Tester')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Middle Name_middle'), 'testre')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Username_last'), 'testre')

//TestObject inputField = WebUI.click(findTestObject('MCC Portal/Add Patient/div_Date of Birth'))
//WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Date of Birth_r8'), '09/08/1990')
TestObject inputField = findTestObject('MCC Portal/Add Patient/input_Date of Birth_r8')

CustomKeywords.'com.utilities.Helper.fillTheDateField'(inputField)

WebUI.delay(4)

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Mobile Number_IMaskInput-Wed Sep 24 2_b2f579'), '(999) 999-9999')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Email_email'), 'Test.test@gmail.com')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Hospital Account Record_hospital_acc_record'), '2276387123')

WebUI.click(findTestObject('MCC Portal/Add Patient/div_Admittance Date'))

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Admittance Date_rb'), '09/09/2025')

WebUI.click(findTestObject('MCC Portal/Add Patient/div_Are you a citizen of the USA'))

WebUI.click(findTestObject('MCC Portal/Add Patient/li_Yes'))

//WebUI.click(findTestObject('MCC Portal/Add Patient/div_Social Security Number'))
WebUI.setText(findTestObject('MCC Portal/Add Patient/ssn'), '888-88-8888')

WebUI.click(findTestObject('MCC Portal/Add Patient/div_Gender'))

WebUI.click(findTestObject('MCC Portal/Add Patient/li_Male'))

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Address_addressline1'), 'test')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Apartment, Suite, Etc_addressline2'), 'test')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_City_city'), 'mumbai')

WebUI.click(findTestObject('MCC Portal/Add Patient/div_State'))

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_State_state'), 'illinois')

WebUI.click(findTestObject('MCC Portal/Add Patient/li_Illinois'))

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Zip Code_zip'), '88888')

// Health Insurance
scrollAndClick(findTestObject('MCC Portal/Add Patient/label_Do you currently have health insuranc_53ac67'))

scrollAndClick(findTestObject('MCC Portal/Add Patient/Page_MyCareCoverage/input_Yes_rm'))

// Accident related
scrollAndClick(findTestObject('MCC Portal/Add Patient/label_Does this visit relate to an accident'))

scrollAndClick(findTestObject('MCC Portal/Add Patient/Page_MyCareCoverage/input_Yes_rn'))

// Incarcerated
scrollAndClick(findTestObject('MCC Portal/Add Patient/label_Are you currently incarcerated'))

scrollAndClick(findTestObject('MCC Portal/Add Patient/Page_MyCareCoverage/input_Yes_ro'))

// Foster care
scrollAndClick(findTestObject('MCC Portal/Add Patient/label_Were you ever in foster care'))

scrollAndClick(findTestObject('MCC Portal/Add Patient/Page_MyCareCoverage/input_Yes_rp'))

// Last 60 days / upcoming 6 months
scrollAndClick(findTestObject('MCC Portal/Add Patient/label_In the last 60 days or the upcoming 6_5b7b04'))

scrollAndClick(findTestObject('MCC Portal/Add Patient/Page_MyCareCoverage/input_Yes_rq'))

// Income Source
scrollAndClick(findTestObject('MCC Portal/Add Patient/div_Income SourceYour income is an importan_f6d6f4'))

scrollAndClick(findTestObject('MCC Portal/Add Patient/button_No Income Source'))

// Job loss in last 6 months
scrollAndClick(findTestObject('MCC Portal/Add Patient/label_Did you lose your job in the last 6 months'))

scrollAndClick(findTestObject('MCC Portal/Add Patient/radio_No_rv'))

WebUI.click(findTestObject('MCC Portal/Add Patient/button_Continue'))

WebUI.delay(4)

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/confirmation_Confirm'))

WebUI.delay(4)

WebUI.click(findTestObject('MCC Portal/Add Patient/button_Continue_1'))

WebUI.delay(4)

WebUI.click(findTestObject('Add Patient Information/Page_MyCareCoverage/button_Submit (1)'))

WebUI.delay(4)

WebUI.click(findTestObject('MCC Portal/Add Patient/div_Submitted Information'))

// Log step
WebUI.comment('🔹 Verifying: No income sources selected message is displayed')

// Create a TestObject for the overlay message
TestObject noIncomeMessage = new TestObject('No_Income_Message')

noIncomeMessage.addProperty('xpath', ConditionType.EQUALS, '//div[contains(@class,\'MuiBox-root\') and text()=\'No income sources have been selected by the individual.\']')

// Scroll to the element first
WebUI.scrollToElement(noIncomeMessage, 5)

// Wait for message to appear (up to 10 seconds)
WebUI.waitForElementVisible(noIncomeMessage, 10)

// Verify the message is present
WebUI.verifyElementPresent(noIncomeMessage, 5)

WebUI.comment('✅ Verified: "No income sources have been selected by the individual." message is displayed')

def scrollAndClick(TestObject to, int timeout = 5) {
    WebUI.scrollToElement(to, timeout)

    WebUI.click(to)
}
