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

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Social Security Number'))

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

TestObject yesForAccident = new TestObject("yesForAccident")
yesForAccident.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//label[contains(text(),'Does this visit relate to an accident')]/following::input[@type='radio' and @value='yes'][1]"
)

WebUI.click(yesForAccident)
/*
// Accident related
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/label_Does this visit relate to an accident'))

scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Yes_rn'))
*/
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
WebUI.delay(4)

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Accident Type'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/li_Auto'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/h3_Auto Accident Details'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Number of vehicles involvedNumber of ve_54872e'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Number of vehicles involved'))

WebUI.setText(findTestObject('accvisit/Page_MyCareCoverage/input_Number of vehicles involved_number_of_d95dc0'), '2')

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Who was responsible for the accidentWho_d4ee59'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Who was responsible for the accident'))

WebUI.setText(findTestObject('accvisit/Page_MyCareCoverage/input_Who was responsible for the accident__afa22a'), 'test')

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/label_Were you the driver or a passenger'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/label_Passenger'))

//WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/input_Driver_r1s'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Attorney InformationDo you have an atto_bf7361'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/label_Do you have an attorney involved for _8684dd'))

TestObject radioNo = findTestObject('Object Repository/accvisit/Page_MyCareCoverage/radio_AttorneyInvolved_No')

WebUI.waitForElementVisible(radioNo, 10)
WebUI.waitForElementClickable(radioNo, 10)
WebUI.click(radioNo)

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Signature of Patient  Legal Representat_4d54af'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/p_Signature of Patient  Legal Representative'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/canvas__sigPad'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_PhonePhone'))

WebUI.setText(findTestObject('Object Repository/accvisit/Page_MyCareCoverage/input_Phone'), '(888) 888-8888')

// ==========================================
// Verify YES selected (Phone question)
// ==========================================

// Scroll to phone label
TestObject phoneLabel = new TestObject("phoneLabel")
phoneLabel.addProperty("xpath", ConditionType.EQUALS,
        "//label[contains(text(),'contact you by your mobile phone')]")
WebUI.scrollToElement(phoneLabel, 5)

// YES radio button for phone question
TestObject phoneYes = new TestObject("phoneYes")
phoneYes.addProperty("xpath", ConditionType.EQUALS,
        "//label[contains(text(),'contact you by your mobile phone')]/following::input[@type='radio' and @value='yes'][1]")

// Verify YES is selected
WebUI.verifyElementChecked(phoneYes, 5)


// ==========================================
// Verify YES selected (Email question)
// ==========================================

// Scroll to email label
TestObject emailLabel = new TestObject("emailLabel")
emailLabel.addProperty("xpath", ConditionType.EQUALS,
        "//label[contains(text(),'contact you by your email')]")
WebUI.scrollToElement(emailLabel, 5)

// YES radio button for email question
TestObject emailYes = new TestObject("emailYes")
emailYes.addProperty("xpath", ConditionType.EQUALS,
        "//label[contains(text(),'contact you by your email')]/following::input[@type='radio' and @value='yes'][1]")

// Verify YES is selected
WebUI.verifyElementChecked(emailYes, 5)


// ==========================================
// Take Screenshot
// ==========================================
WebUI.takeScreenshot()


/*WebUI.click(findTestObject('Object Repository/accvisit/Page_MyCareCoverage/button_Continue'))

WebUI.delay(4)*/
WebUI.click(findTestObject('Object Repository/accvisit/Page_MyCareCoverage/button_Continue_SecondPage'))

WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/accvisit/Page_MyCareCoverage/button_Continue_1'))

WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/accvisit/Page_MyCareCoverage/button_Submit'))

WebUI.delay(4)

// Dynamic TestObject for the label
TestObject relateLabel = new TestObject()
relateLabel.addProperty("xpath", ConditionType.EQUALS, "//p[text()='Relate to Accident:']")

// Dynamic TestObject for value 'Yes'
TestObject relateValue = new TestObject()
relateValue.addProperty("xpath", ConditionType.EQUALS, "//p[text()='Relate to Accident:']/following-sibling::p")

// Scroll to label
WebUI.scrollToElement(relateLabel, 5)

// Get the actual value
String accidentValue = WebUI.getText(relateValue)

// Validate
if (accidentValue.equalsIgnoreCase('Yes')) {
	WebUI.comment("✅ Relate to Accident is YES")
} else {
	WebUI.comment("❌ Relate to Accident is NOT Yes → Value found: " + accidentValue)
}

// Take screenshot
WebUI.takeScreenshot()

def scrollAndClick(TestObject to, int timeout = 5) {
	WebUI.scrollToElement(to, timeout)

	WebUI.click(to)
}
/* this is required
WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue_1'))

WebUI.delay(4)

/*WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Sign Authorization Form'))

WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/p_Clients Signature'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/canvas__sigPad'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/canvas__sigPad'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue'))

WebUI.delay(4)
*/ /*
WebUI.click(findTestObject('Add Patient Information/Page_MyCareCoverage/button_Submit (1)'))

WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Submitted Information'))
*/ 