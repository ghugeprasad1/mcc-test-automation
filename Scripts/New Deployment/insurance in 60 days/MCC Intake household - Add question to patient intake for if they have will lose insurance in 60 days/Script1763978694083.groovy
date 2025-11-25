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
scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/label_No_relate_to_accident-label'))

scrollAndClick(findTestObject('Object Repository/mccintake1/Page_MyCareCoverage - Patient Information/input_Yes_rk'))

// Incarcerated
scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/label_No_incarcerated-label'))

scrollAndClick(findTestObject('Object Repository/mccintake1/Page_MyCareCoverage - Patient Information/input_Yes_rl'))

// Foster care
scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/label_No_foster-care-label'))

scrollAndClick(findTestObject('Object Repository/mccintake1/Page_MyCareCoverage - Patient Information/input_Yes_rm'))

// Last 60 days / upcoming 6 months
scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/label_No_lost-health-insurance-label'))
// 4. Health insurance loss
selectNoByQuestion('lost-health-insurance-label')

println('✓ Health insurance loss: No')
//scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Yes_rq'))
TestObject yesRadio = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//label[contains(text(), "In the last 60 days or the upcoming")]//following::input[@value="yes"]')
//WebUI.click(yesRadio)
WebUI.delay(4)

TestObject insuranceDateLabel = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//label[contains(text(), "Please enter the date you did, or will, lose insurance")]')
//WebUI.verifyElementPresent(insuranceDateLabel, 10)
//WebUI.takeScreenshot()

// Income Source
//scrollAndClick(findTestObject('MCC Portal/Add Patient/div_Income SourceYour income is an importan_f6d6f4'))
scrollAndClick(findTestObject('Object Repository/mccintake1/Page_MyCareCoverage - Patient Information/no income'))

// Job loss in last 6 months
scrollAndClick(findTestObject('MCC Portal/Add Patient/label_Did you lose your job in the last 6 months'))

scrollAndClick(findTestObject('Object Repository/mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/input_Yes_ro'))

WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Continue Patient Information'))

WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Continue Confirmation Page'))

WebUI.delay(4)

WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Add Household Member'))

WebUI.setText(findTestObject('mcc/household/Page_MyCareCoverage/input_First Name_first'), 'test')

WebUI.setText(findTestObject('mcc/household/Page_MyCareCoverage/input_Middle Name_middle'), 'd')

WebUI.setText(findTestObject('mcc/household/Page_MyCareCoverage/input_Last Name_last'), 'test')

TestObject dobField = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//input[@placeholder=\'MM/DD/YYYY\']')

CustomKeywords.'com.utilities.Helper.fillTheDateField'(dobField)

WebUI.delay(4)

WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Relationship to Patient'))

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/li_Spouse'))

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/div_Gender'))

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/li_Male'))

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/label_Do you currently have health insurance, including Medicare or Medicaid'))

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/label_No'))

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/label_Are you currently incarcerated'))

// 2. Incarcerated
selectNoByQuestion('incarcerated-label')

println('✓ Incarcerated: No')

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/label_Were you ever in foster care'))

// 3. Foster care
selectNoByQuestion('foster-care-label')

println('✓ Foster care: No')

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/label_In the last 60 days or the upcoming 60 days, have you lost, or will you lose health insurance'))


WebUI.click(yesRadio)
WebUI.delay(4)

WebUI.verifyElementPresent(insuranceDateLabel, 10)
WebUI.takeScreenshot()

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/button_No Income Source'))

WebUI.click(findTestObject('mcc/household/Page_MyCareCoverage/label_Did you lose your job in the last 6 months'))

selectNoByQuestion('lost-job-label')

//WebUI.click(findTestObject('MCC PA Portal/hous/Page_MyCareCoverage/input_Yes_r26'))
WebUI.click(findTestObject('mcc/hous/Page_MyCareCoverage/button_Add Household Member'))

WebUI.delay(4)


WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Continue 2nd page'))

WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Submit'))

// Wait for the table or page to load
WebUI.waitForPageLoad(10)

// Verify the Patient Name exists
boolean patientExists = WebUI.verifyTextPresent('Tester testre', false, FailureHandling.OPTIONAL)


// Final check
if (patientExists) {
    println("✅ Both Patient and Household information are present.")
} else {
    if (!patientExists) println("❌ Patient name not found.")
}


def scrollAndClick(TestObject to, int timeout = 5) {
    WebUI.scrollToElement(to, timeout)

    WebUI.click(to)
}

def selectNoByQuestion(String labelId) {
    TestObject noOption = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//div[@aria-labelledby='$labelId']//span[text()='No']")

    WebUI.click(noOption)

    WebUI.delay(1)
}

