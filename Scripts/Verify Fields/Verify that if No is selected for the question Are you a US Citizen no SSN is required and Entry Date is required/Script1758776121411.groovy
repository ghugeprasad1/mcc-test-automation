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

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/li_No'))

TestObject ssnLabel = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//label[text()="Social Security Number"]')
WebUI.verifyElementNotPresent(ssnLabel, 10)
println('SSN field is not visible')
WebUI.takeScreenshot()

TestObject dateField = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//input[@id=":ru:"]')
WebUI.waitForElementPresent(dateField, 10)

//Future date error
WebUI.click(dateField)
WebUI.delay(1)
WebUI.sendKeys(dateField, "01/30/2040")
WebUI.delay(4)

TestObject futureDateError = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//p[text()="Date cannot be in the future."]')
WebUI.verifyElementPresent(futureDateError, 10)
println('Date selected is from Future')
WebUI.takeScreenshot()
// CLEAR THE FIELD FIRST - Select all text and delete
WebUI.sendKeys(dateField, Keys.chord(Keys.CONTROL, 'a'))
WebUI.delay(1)
WebUI.sendKeys(dateField, "") // This clears the selected text
WebUI.delay(1)
//Future date error
WebUI.click(dateField)
WebUI.delay(1)
WebUI.sendKeys(dateField, "01/30/1990")
WebUI.delay(4)
println('Date selected before DOB ')
WebUI.takeScreenshot()

// CLEAR THE FIELD FIRST - Select all text and delete
WebUI.sendKeys(dateField, Keys.chord(Keys.CONTROL, 'a'))
WebUI.delay(1)
WebUI.sendKeys(dateField, "") // This clears the selected text
WebUI.delay(1)


WebUI.click(dateField)
WebUI.delay(4)

// Calculate date exactly 1 months ago from today
def today = new Date()
def calendar = Calendar.getInstance()
calendar.setTime(today)
calendar.add(Calendar.MONTH, -1)
def threeMonthsAgo = calendar.getTime()

// Format the date as MM/dd/yyyy
def month = (threeMonthsAgo.month + 1).toString().padLeft(2, '0')
def day = threeMonthsAgo.date.toString().padLeft(2, '0')
def year = threeMonthsAgo.year + 1900
def dateString = "${month}/${day}/${year}"

WebUI.sendKeys(dateField, dateString)
WebUI.delay(2)

WebUI.verifyElementNotPresent(futureDateError, 10)
println('Date selected is not from Future')
WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/div_Gender'))

WebUI.click(findTestObject('Object Repository/MCC PA Portal/Add Patient/Page_MyCareCoverage/li_Male'))


def scrollAndClick(TestObject to, int timeout = 5) {
	WebUI.scrollToElement(to, timeout)

	WebUI.click(to)
}

