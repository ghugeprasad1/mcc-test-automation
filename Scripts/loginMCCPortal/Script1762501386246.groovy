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

WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.communityURL)

WebUI.maximizeWindow()

WebUI.setText(findTestObject('MCC Portal/Login/username'), GlobalVariable.username)

WebUI.setEncryptedText(findTestObject('MCC Portal/Login/password'), GlobalVariable.password)

WebUI.click(findTestObject('MCC Portal/Login/Page_MyCareCoverage/div_reCAPTCHA_recaptcha-checkbox-border'))

WebUI.click(findTestObject('MCC Portal/Login/login Button'))

// ✅ Check and click each menu safely
checkAndClick('MCC Portal/Menu/div_Dashboard', 'Dashboard')

checkAndClick('MCC Portal/Menu/div_Patients', 'Patients')

checkAndClick('MCC Portal/Menu/div_Add Patient', 'AddPatient')

checkAndClick('MCC Portal/Menu/div_Import  Export', 'ImportExport')

checkAndClick('MCC Portal/Menu/div_Account', 'Account') /**
 * Helper method: verifies, clicks, takes screenshot, or logs "not present"
 */

def checkAndClick(String objectPath, String menuName) {
    TestObject obj = findTestObject(objectPath)

    if (WebUI.waitForElementPresent(obj, 5, FailureHandling.OPTIONAL)) {
        WebUI.click(obj)

        WebUI.delay(5)

        WebUI.takeScreenshot('C:\\Users\\PrasadGhuge_umc6ok9\\Downloads\\' + menuName + 'test.png')

        println('✅ Clicked and captured screenshot for: ' + menuName)
    } else {
        println('❌ Menu not present: ' + menuName)
    }
}

