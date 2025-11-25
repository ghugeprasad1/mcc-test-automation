import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.common.WebUiCommonHelper
import org.openqa.selenium.WebElement

// Step 1: Login
WebUI.callTestCase(findTestCase('Login MCC'), [:], FailureHandling.STOP_ON_FAILURE)

// STEP 1: READ DASHBOARD COUNT BEFORE CLICKING ANY TILE
TestObject dashboardCountObj = new TestObject('Dashboard_Tile_Count')
dashboardCountObj.addProperty('xpath', ConditionType.EQUALS, "//h5[contains(@class,'MuiTypography-h5')]")

WebUI.waitForElementVisible(dashboardCountObj, 10)
String dashboardCountText = WebUI.getText(dashboardCountObj).trim()
int dashboardCount = Integer.parseInt(dashboardCountText)


WebUI.comment('🔹 Verifying: Closed Accounts > Status = Do Not Contact / Exhausted / Duplicate')

// Step 1: Click the Closed Accounts tile
WebUI.click(findTestObject('landing page/Page_MyCareCoverage/p_Closed Accounts'))

WebUI.delay(2)
