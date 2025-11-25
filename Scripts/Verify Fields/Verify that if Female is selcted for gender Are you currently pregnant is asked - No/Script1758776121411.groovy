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

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_First Name_first'), 
    'Tester')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Middle Name_middle'), 
    'testre')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Username_last'), 'testre')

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

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Social Security Number'))

TestObject ssnField = new TestObject('dynamicSSN')

ssnField.addProperty('xpath', ConditionType.EQUALS, '//input[contains(@name,\'ssn-\')]')

WebUI.setText(ssnField, '888-88-8888')

WebUI.delay(2)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Gender'))

WebUI.click(findTestObject('Object Repository/ssn/Page_MyCareCoverage/li_Female'))

TestObject pregnantQuestion = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//label[text()="Are you currently pregnant?"]')

WebUI.verifyElementPresent(pregnantQuestion, 10)
println('✓Verified Are you currently pregnant question visible for Female option')
WebUI.takeScreenshot()

WebUI.click(findTestObject('ssn/Page_MyCareCoverage/div_Are you currently pregnant'))

TestObject pregnantDropdown = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//input[@id="currently_pregnant"]')
WebUI.waitForElementPresent(pregnantDropdown, 10)

// Click to open dropdown
WebUI.click(pregnantDropdown)
WebUI.delay(2)

// Select "No" option from dropdown
TestObject noOption = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="No"]')
WebUI.click(noOption)
WebUI.delay(2)

TestObject pregnantLast3Months = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//input[@id="pregnant_last_3_months"]')
WebUI.verifyElementPresent(pregnantLast3Months, 10)
println('✓Verified Were you pregnant in the last 3 months question visible for No option in Are you pregnant')
WebUI.takeScreenshot()
WebUI.waitForElementPresent(pregnantLast3Months, 10)

// Click to open dropdown
WebUI.click(pregnantLast3Months)
WebUI.delay(2)

WebUI.click(noOption)
WebUI.delay(2)

TestObject pregnancyEndedLabel = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//label[text()="Date pregnancy ended?"]')
WebUI.verifyElementNotPresent(pregnancyEndedLabel, 10)
WebUI.takeScreenshot()
println('✓Verified Date pregnancy ended question not visible for No option')

// Click to open dropdown
WebUI.click(pregnantLast3Months)
WebUI.delay(2)

// Select "Yes" option from dropdown
TestObject yesOption = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[text()="Yes"]')
WebUI.click(yesOption)
WebUI.delay(2)

WebUI.verifyElementPresent(pregnancyEndedLabel, 10)
WebUI.takeScreenshot()
println('✓Verified Date pregnancy ended question visible for Yes option')

// Test with 4 months ago (should show error)
TestObject pregnancyEndedField = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//input[@id=":r13:"]')
WebUI.waitForElementPresent(pregnancyEndedField, 10)

WebUI.click(pregnancyEndedField)
WebUI.delay(1)
WebUI.sendKeys(pregnancyEndedField, "12/12/1990")
WebUI.delay(4)

TestObject dateErrorMsg = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Date must be within the last 3 months."]')
WebUI.verifyElementPresent(dateErrorMsg, 5)
println('Date is not within 3 months')
WebUI.takeScreenshot()
WebUI.delay(4)

// CLEAR THE FIELD FIRST - Select all text and delete
WebUI.sendKeys(pregnancyEndedField, Keys.chord(Keys.CONTROL, 'a'))
WebUI.delay(1)
WebUI.sendKeys(pregnancyEndedField, "") // This clears the selected text
WebUI.delay(1)

//Future date error 
WebUI.click(pregnancyEndedField)
WebUI.delay(1)
WebUI.sendKeys(pregnancyEndedField, "12/12/2027")
WebUI.delay(4)

TestObject futureDateError = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Date cannot be in the future."]')
WebUI.verifyElementPresent(futureDateError, 10)
println('Date selected is in the future.')
WebUI.takeScreenshot()
WebUI.delay(4)
// CLEAR THE FIELD FIRST - Select all text and delete
WebUI.sendKeys(pregnancyEndedField, Keys.chord(Keys.CONTROL, 'a'))
WebUI.delay(1)
WebUI.sendKeys(pregnancyEndedField, "") // This clears the selected text
WebUI.delay(1)

// Now test with 3 months ago (should be valid)
WebUI.click(pregnancyEndedField)
WebUI.delay(4)

// Calculate date exactly 3 months ago from today
def today = new Date()
def calendar = Calendar.getInstance()
calendar.setTime(today)
calendar.add(Calendar.MONTH, -3)
def threeMonthsAgo = calendar.getTime()

// Format the date as MM/dd/yyyy
def month = (threeMonthsAgo.month + 1).toString().padLeft(2, '0')
def day = threeMonthsAgo.date.toString().padLeft(2, '0')
def year = threeMonthsAgo.year + 1900
def dateString = "${month}/${day}/${year}"

WebUI.sendKeys(pregnancyEndedField, dateString)
WebUI.delay(2)
// Verify no error message
WebUI.verifyElementNotPresent(dateErrorMsg, 5)
println("✓ No error for date 3 months ago: " + dateString)

WebUI.verifyElementNotPresent(dateErrorMsg, 10)
WebUI.takeScreenshot()


WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Address_addressline1'), 
    'test')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Apartment, Suite, Etc_addressline2'), 
    'test')

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_City_city'), 'mumbai')

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_State'))

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_State_state'), 'illinois')

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/li_Illinois'))

WebUI.setText(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/input_Zip Code_zip'), '888888')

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

TestObject noIncomeButton = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//button[text()="No Income Source"]')
WebUI.click(noIncomeButton)

// Job loss in last 6 months
scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/label_Did you lose your job in the last 6 months'))

//scrollAndClick(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/radio_No_rv'))
TestObject noRadio = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//label[contains(text(), "Did you lose your job")]//following::input[@value="no"]')
WebUI.click(noRadio)
WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue'))

WebUI.delay(4)

WebUI.click(findTestObject('MCC PA Portal/Add Patient/Page_MyCareCoverage/confirmation_Confirm'))

WebUI.delay(4)

WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/button_Continue_1'))

WebUI.delay(4)

WebUI.click(findTestObject('Add Patient Information/Page_MyCareCoverage/button_Submit (1)'))

WebUI.delay(4)

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Submitted Information'))

TestObject genderLabel = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Gender:"]')

TestObject genderValue = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Female"]')

WebUI.verifyElementPresent(genderLabel, 10)

WebUI.verifyElementPresent(genderValue, 10)

println('✓ Gender label and value verified')

// Verify Currently Pregnant: No
TestObject currentlyPregnantLabel = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Currently Pregnant:"]')
TestObject currentlyPregnantValue = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="No"]')
WebUI.verifyElementPresent(currentlyPregnantLabel, 10)
WebUI.verifyElementPresent(currentlyPregnantValue, 10)
println("✓ Currently Pregnant: No verified")

// Verify Pregnant Last 3 Months: Yes
TestObject pregnantLast3MonthsLabel = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Pregnant Last 3 Months:"]')
TestObject pregnantLast3MonthsValue = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Yes"]')
WebUI.verifyElementPresent(pregnantLast3MonthsLabel, 10)
WebUI.verifyElementPresent(pregnantLast3MonthsValue, 10)
println("✓ Pregnant Last 3 Months: Yes verified")

WebUI.takeScreenshot()

def scrollAndClick(TestObject to, int timeout = 5) {
    WebUI.scrollToElement(to, timeout)

    WebUI.click(to)
}

