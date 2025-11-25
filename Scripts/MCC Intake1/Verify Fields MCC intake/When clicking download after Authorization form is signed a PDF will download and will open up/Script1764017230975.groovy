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

// Step 2: Click the input field to open dropdown
WebUI.waitForElementClickable(stateInput, 10)

WebUI.click(stateInput)

// Step 3: Wait for dropdown to load
WebUI.delay(1)

// Step 4: Create TestObject for Indiana option
TestObject indianaOption = new TestObject('indianaOption')

indianaOption.addProperty('xpath', ConditionType.EQUALS, '//li[contains(normalize-space(.), \'Indiana\')]')

// Step 5: Click on Indiana
WebUI.waitForElementVisible(indianaOption, 10)

WebUI.click(indianaOption)

// Step 6 (Optional): Verify selected value
String selectedValue = WebUI.getAttribute(stateInput, 'value')

WebUI.verifyMatch(selectedValue, 'Indiana', false)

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

WebUI.click(findTestObject('mcc/Page_MyCareCoverage - Patient Information/Page_MyCareCoverage - Patient Information/Continue 2nd page'))

WebUI.click(findTestObject('mcc/Add Patient/Sign Authorization Form'))

WebUI.executeJavaScript('\nvar c = document.querySelector(\'canvas.sigPad\');\nvar rect = c.getBoundingClientRect();\n\n// Create simulated stroke points\nfunction fireMouseEvent(type, x, y) {\n    var evt = new MouseEvent(type, {\n        clientX: rect.left + x,\n        clientY: rect.top + y,\n        bubbles: true,\n        cancelable: true,\n        view: window\n    });\n    c.dispatchEvent(evt);\n}\n\n// Simulate drawing letter "P"\nfireMouseEvent(\'mousedown\', 20, 20);\nfireMouseEvent(\'mousemove\', 20, 80);\nfireMouseEvent(\'mousemove\', 60, 20);\nfireMouseEvent(\'mousemove\', 60, 50);\nfireMouseEvent(\'mousemove\', 20, 50);\nfireMouseEvent(\'mouseup\', 20, 50);\n', 
    null)

// Create dynamic TestObject for SSN input
TestObject ssnInput = new TestObject('ssnInput')

ssnInput.addProperty('xpath', ConditionType.EQUALS, '//input[starts-with(@name,\'ssnv2\')]')

// Wait and enter SSN
WebUI.waitForElementVisible(ssnInput, 10)

WebUI.setText(ssnInput, '888-88-8888')

println("When clicking 'Review and Sign' for the Authorization form, the user should be taken directly to the signature portion.")
println("When clicking 'Review' after the Authorization form is signed, a PDF of the AR form with the signature and SSN filled out should appear.")


WebUI.click(findTestObject('mcc/Add Patient/button_Continue'))
TestObject downloadBtn = new TestObject()
downloadBtn.addProperty("xpath", ConditionType.EQUALS, "//button[contains(.,'Download')]")

WebUI.click(downloadBtn)


WebUI.click(downloadBtn)
println("AR Form Downloaded")
WebUI.delay(4)
// Take screenshot
WebUI.takeScreenshot()

TestObject shareBtn = new TestObject('shareBtn')
shareBtn.addProperty('xpath', ConditionType.EQUALS, "//button[contains(., 'Share')]")

WebUI.waitForElementVisible(shareBtn, 20)
WebUI.waitForElementClickable(shareBtn, 20)
WebUI.click(shareBtn)
println("Sharing AR form")
WebUI.delay(4)
// Take screenshot
WebUI.takeScreenshot()


// ----- Email Input -----
TestObject emailInput = new TestObject()
emailInput.addProperty("xpath", ConditionType.EQUALS, "//input[@id='email']")
WebUI.setText(emailInput, "Test.test@gmail.com")

// ----- Phone Input -----
TestObject phoneInput = new TestObject()
phoneInput.addProperty("xpath", ConditionType.EQUALS, "//input[@id='phone']")
WebUI.setText(phoneInput, "9876543210")
// Take screenshot
WebUI.takeScreenshot()
// Create dynamic TestObject for Send Link button
TestObject sendLinkBtn = new TestObject()
sendLinkBtn.addProperty("xpath", ConditionType.EQUALS, "//button[.//text()[contains(.,'Send Link')]]")
// Take screenshot
WebUI.takeScreenshot()
// Click the button
WebUI.click(sendLinkBtn)

WebUI.delay(4)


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

WebUI.click(findTestObject('mcc/Add Patient/button_Submit (1)'))

def scrollAndClick(TestObject to, int timeout = 5) {
    WebUI.scrollToElement(to, timeout)

    WebUI.click(to)
}

def selectNoByQuestion(String labelId) {
    TestObject noOption = new TestObject().addProperty('xpath', ConditionType.EQUALS, "//div[@aria-labelledby='$labelId']//span[text()='No']")

    WebUI.click(noOption)

    WebUI.delay(1)
}

