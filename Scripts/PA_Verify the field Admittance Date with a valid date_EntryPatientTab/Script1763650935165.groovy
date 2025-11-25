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
import java.text.SimpleDateFormat as SimpleDateFormat
import java.util.Date as Date

try {
 
	String today = new SimpleDateFormat('MM/dd/yyyy').format(new Date())
	WebUI.comment('Today\'s date is: ' + today)
	
	// Adjust for timezone difference (subtract 1 day)
	Date currentDate = new Date()
	Calendar cal = Calendar.getInstance()
	cal.setTime(currentDate)
	cal.add(Calendar.DATE, -1)
	String expectedDate = new SimpleDateFormat('MM/dd/yyyy').format(cal.getTime())
	
    WebUI.callTestCase(findTestCase('Login MCC'), [:], FailureHandling.STOP_ON_FAILURE)

    WebUI.click(findTestObject('Page_MyCareCoverage/PatientTab'))

    WebUI.click(findTestObject('Page_MyCareCoverage/button_Add Patient'))

    WebUI.verifyElementPresent(findTestObject('Page_MyCareCoverage/Input_AdmittanceDate'), 0)

    WebUI.click(findTestObject('Page_MyCareCoverage/Input_AdmittanceDate'))

    // Get the input's value attribute
    WebUI.sendKeys(findTestObject('Page_MyCareCoverage/Input_AdmittanceDate'), today)

    String webDate = WebUI.getAttribute(findTestObject('Page_MyCareCoverage/Input_AdmittanceDate'), 'value')
    
    // Verify the value matches expected adjusted date
    WebUI.verifyMatch(webDate, expectedDate, false)

}
catch (Exception e) {
    WebUI.comment('❌ Test failed: ' + e.getMessage())

    WebUI.takeScreenshot()

    throw e
} 
// You can log or take a screenshot here if needed
// rethrow for reporting
finally { 
    WebUI.closeBrowser()
}

