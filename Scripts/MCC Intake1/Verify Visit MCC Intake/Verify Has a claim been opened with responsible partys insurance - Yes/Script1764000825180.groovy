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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://community-dev.revone.io/mcc_intake/?path=sign_in')

// Dynamic iframe
TestObject recaptchaFrame = new TestObject('recaptchaFrame')

recaptchaFrame.addProperty('xpath', ConditionType.EQUALS, '//iframe[contains(@name,\'a-\') and contains(@src,\'recaptcha\')]')

WebUI.waitForElementVisible(recaptchaFrame, 10)

WebUI.switchToFrame(recaptchaFrame, 10)

// Dynamic checkbox
TestObject recaptchaCheckbox = new TestObject('recaptchaCheckbox')

recaptchaCheckbox.addProperty('xpath', ConditionType.EQUALS, '//span[@id=\'recaptcha-anchor\']')

WebUI.waitForElementClickable(recaptchaCheckbox, 10)

WebUI.click(recaptchaCheckbox)

// Return to main page
WebUI.switchToDefaultContent()

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_First Name_first'), 'Tester')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Middle Name_middle'), 'testre')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Username_last'), 'testre')

TestObject inputField = findTestObject('MCC Portal/Add Patient/input_Date of Birth_r8')

CustomKeywords.'com.utilities.Helper.fillTheDateField'(inputField)

WebUI.delay(4)

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Mobile Number_IMaskInput-Wed Sep 24 2_b2f579'), '(999) 999-9999')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Email_email'), 'Test.test@gmail.com')

// Step 1: Click the "Are you a citizen" input box
TestObject citizenInput = new TestObject('citizenInput')

citizenInput.addProperty('xpath', ConditionType.EQUALS, '//input[@id=\'citizen\']')

WebUI.waitForElementClickable(citizenInput, 10)

WebUI.click(citizenInput)

// Step 2: Wait for the dropdown to appear
TestObject yesOption = new TestObject('yesOption')

yesOption.addProperty('xpath', ConditionType.EQUALS, '//li[normalize-space()=\'Yes\']')

WebUI.waitForElementVisible(yesOption, 10)

// Step 3: Click "Yes"
WebUI.click(yesOption)

WebUI.setText(findTestObject('mcc/Page_MyCareCoverage - Patient Information/ssn intake'), '888-88-8888')

WebUI.click(findTestObject('MCC Portal/Add Patient/div_Gender'))

WebUI.click(findTestObject('MCC Portal/Add Patient/li_Male'))

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Address_addressline1'), 'test')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Apartment, Suite, Etc_addressline2'), 'test')

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_City_city'), 'mumbai')

// Step 1: Create TestObject for the State input
TestObject stateInput = new TestObject('stateInput')

stateInput.addProperty('xpath', ConditionType.EQUALS, '//input[@id=\'state\']')

// Step 2: Click the input to open dropdown
WebUI.waitForElementClickable(stateInput, 10)

WebUI.click(stateInput)

// Step 3: Wait for dropdown list to appear
WebUI.delay(1)

// Step 4: Create TestObject for Illinois option in dropdown
TestObject illinoisOption = new TestObject('illinoisOption')

illinoisOption.addProperty('xpath', ConditionType.EQUALS, '//li[contains(normalize-space(.), \'Illinois\')]')

// Step 5: Wait and click on “Illinois”
WebUI.waitForElementVisible(illinoisOption, 10)

WebUI.click(illinoisOption)

// Step 6 (Optional): Verify value in the input field
String selectedValue = WebUI.getAttribute(stateInput, 'value')

WebUI.verifyMatch(selectedValue, 'Illinois', false)

WebUI.setText(findTestObject('MCC Portal/Add Patient/input_Zip Code_zip'), '88888')

// Health Insurance
scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/label_Additional Information_has-insurance-label'))

scrollAndClick(findTestObject('Object Repository/mccintake1/Page_MyCareCoverage - Patient Information/input_Yes_rj'))

// Accident related
TestObject yesForAccident = new TestObject("yesForAccident")
yesForAccident.addProperty(
	"xpath",
	ConditionType.EQUALS,
	"//label[contains(text(),'Does this visit relate to an accident')]/following::input[@type='radio' and @value='yes'][1]"
)

WebUI.click(yesForAccident)

// Incarcerated
scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/label_No_incarcerated-label'))

scrollAndClick(findTestObject('Object Repository/mccintake1/Page_MyCareCoverage - Patient Information/input_Yes_rl'))

// Foster care
scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/label_No_foster-care-label'))

scrollAndClick(findTestObject('Object Repository/mccintake1/Page_MyCareCoverage - Patient Information/input_Yes_rm'))

// Last 60 days / upcoming 6 months
scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/label_No_lost-health-insurance-label'))

//scrollAndClick(findTestObject('MCC Portal/Add Patient/label_In the last 60 days or the upcoming 6_5b7b04'))
scrollAndClick(findTestObject('Object Repository/mccintake1/Page_MyCareCoverage - Patient Information/input_Yes_rn'))

// Income Source
//scrollAndClick(findTestObject('MCC Portal/Add Patient/div_Income SourceYour income is an importan_f6d6f4'))
scrollAndClick(findTestObject('Object Repository/mccintake1/Page_MyCareCoverage - Patient Information/no income'))

// Job loss in last 6 months
scrollAndClick(findTestObject('MCC Portal/Add Patient/label_Did you lose your job in the last 6 months'))

scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/input_Yes_ro'))

WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Continue Patient Information'))

WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Continue Confirmation Page'))

WebUI.delay(4)


WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Accident Type'))

WebUI.click(findTestObject('AccidentRelated/Page_MyCareCoverage/li_Other'))

// Set accident details
WebUI.setText(findTestObject('AccidentRelated/Page_MyCareCoverage/input_What was the accident_other_accident_title'), 'Slipped on wet floor')

TestObject inputField1 =findTestObject('AccidentRelated/Page_MyCareCoverage/input_Date of Accident_r1q')

CustomKeywords.'com.utilities.Helper.fillTheDateField'(inputField1)

WebUI.delay(4)

WebUI.setText(findTestObject('AccidentRelated/Page_MyCareCoverage/textarea_Please describe the accident_accident_description'),
	'Minor leg injury during work')

WebUI.setText(findTestObject('AccidentRelated/Page_MyCareCoverage/input_Who is responsible for the accident_who_caused_accident'),
	'John Doe')

WebUI.click(findTestObject('AccidentRelated/Page_MyCareCoverage/label_Has the accident been reported to the responsible party'))

WebUI.click(findTestObject('AccidentRelated/Page_MyCareCoverage/radio_WasAccidentReported_No'))

WebUI.click(findTestObject('AccidentRelated/Page_MyCareCoverage/label_Has a claim been opened with responsible partys insurance'))

WebUI.click(findTestObject('AccidentRelated/Page_MyCareCoverage/radio_ClaimOpened_Yes'))

TestObject claimNumber = new TestObject()
claimNumber.addProperty("id", ConditionType.EQUALS, "responsible_party_claim_number")
WebUI.waitForElementVisible(claimNumber, 10)
WebUI.setText(claimNumber, "CLM-998877")

TestObject insName = new TestObject()
insName.addProperty("id", ConditionType.EQUALS, "responsible_party_insurance_name")
WebUI.waitForElementVisible(insName, 10)
WebUI.setText(insName, "National Insurance Co.")

TestObject insAddress = new TestObject()
insAddress.addProperty("id", ConditionType.EQUALS, "responsible_party_insurance_address")
WebUI.waitForElementVisible(insAddress, 10)
WebUI.setText(insAddress, "221B Baker Street")

TestObject insCity = new TestObject()
insCity.addProperty("id", ConditionType.EQUALS, "responsible_party_insurance_city")
WebUI.waitForElementVisible(insCity, 10)
WebUI.setText(insCity, "London")

TestObject insPhone = new TestObject()
insPhone.addProperty("id", ConditionType.EQUALS, "responsible_party_insurance_phone")
WebUI.waitForElementVisible(insPhone, 10)
WebUI.setText(insPhone, "9876543210")

TestObject insZip = new TestObject()
insZip.addProperty("id", ConditionType.EQUALS, "responsible_party_insurance_zip")

WebUI.waitForElementVisible(insZip, 10)
WebUI.setText(insZip, "40001")


WebUI.comment("Additional Fields for Claim Opened Yes")

// Take screenshot
WebUI.takeScreenshot()

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Attorney InformationDo you have an atto_bf7361'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/label_Do you have an attorney involved for _8684dd'))

TestObject radioNo = findTestObject('Object Repository/accvisit/Page_MyCareCoverage/radio_AttorneyInvolved_No')

WebUI.waitForElementVisible(radioNo, 10)
WebUI.waitForElementClickable(radioNo, 10)
WebUI.click(radioNo)

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Signature of Patient  Legal Representat_4d54af'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/p_Signature of Patient  Legal Representative'))


WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/p_Signature of Patient  Legal Representative'))
// Wait for the canvas to be present
TestObject canvas = new TestObject('dynamicCanvas')
canvas.addProperty('css', ConditionType.EQUALS, 'canvas.sigPad')

WebUI.waitForElementVisible(canvas, 10)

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


def scrollAndClick(TestObject to, int timeout = 5) {
	WebUI.scrollToElement(to, timeout)

	WebUI.click(to)
}

def selectNoByQuestion(String labelId) {
	TestObject noOption = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//div[@aria-labelledby='$labelId']//span[text()='No']")

	WebUI.click(noOption)

	WebUI.delay(1)
}
