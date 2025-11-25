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


WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/li_Auto'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/h3_Auto Accident Details'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Number of vehicles involvedNumber of ve_54872e'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Number of vehicles involved'))

WebUI.setText(findTestObject('accvisit/Page_MyCareCoverage/input_Number of vehicles involved_number_of_d95dc0'), '2')

//WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Who was responsible for the accidentWho_d4ee59'))

//WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Who was responsible for the accident'))
TestObject inputField1 = new TestObject('who_caused_auto_accident')
inputField1.addProperty('id', ConditionType.EQUALS, 'who_caused_auto_accident')

// Click and enter text
WebUI.click(inputField1)
WebUI.setText(inputField1, 'John')
//WebUI.setText(findTestObject('accvisit/Page_MyCareCoverage/input_Who was responsible for the accident__afa22a'), 'test')

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/label_Were you the driver or a passenger'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/label_Passenger'))

//WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/input_Driver_r1s'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Attorney InformationDo you have an atto_bf7361'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/label_Do you have an attorney involved for _8684dd'))

TestObject radioYes = findTestObject('Object Repository/accvisit/Page_MyCareCoverage/radio_AttorneyInvolved_Yes')

WebUI.waitForElementVisible(radioYes, 10)
WebUI.waitForElementClickable(radioYes, 10)
WebUI.click(radioYes)


TestObject attorneyName = new TestObject().addProperty(
	"id", ConditionType.EQUALS, "attorney_name"
)

WebUI.setText(attorneyName, "John Attorney")

// Create dynamic object for attorney phone
TestObject attorneyPhone = new TestObject()
attorneyPhone.addProperty("id", ConditionType.EQUALS, "attorney_phone")

WebUI.waitForElementVisible(attorneyPhone, 10)
WebUI.setText(attorneyPhone, "9876543210")

// Attorney Address
TestObject attorneyAddress = new TestObject()
attorneyAddress.addProperty("id", ConditionType.EQUALS, "attorney_address")
WebUI.waitForElementVisible(attorneyAddress, 10)
WebUI.setText(attorneyAddress, "123 Park Street")

// Attorney City
TestObject attorneyCity = new TestObject()
attorneyCity.addProperty("id", ConditionType.EQUALS, "attorney_city")
WebUI.waitForElementVisible(attorneyCity, 10)
WebUI.setText(attorneyCity, "Mumbai")

// Attorney ZIP
TestObject attorneyZip = new TestObject()
attorneyZip.addProperty("id", ConditionType.EQUALS, "attorney_zip")
WebUI.waitForElementVisible(attorneyZip, 10)
WebUI.setText(attorneyZip, "400001")
WebUI.comment("Additional Information visible for option Yes for Attorney")
// ==========================================
// Take Screenshot
// ==========================================
WebUI.takeScreenshot()

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/div_Signature of Patient  Legal Representat_4d54af'))

WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/p_Signature of Patient  Legal Representative'))
// Wait for the canvas to be present
TestObject canvas = new TestObject('dynamicCanvas')
canvas.addProperty('css', ConditionType.EQUALS, 'canvas.sigPad')

WebUI.waitForElementVisible(canvas, 10)


//WebUI.click(findTestObject('accvisit/Page_MyCareCoverage/canvas__sigPad'))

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
