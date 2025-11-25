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

// ---------- TILE 4: Not Completed Not Logged In ----------
WebUI.comment('🔹 Verifying: Not Completed Not Logged In > Status = No Event')

// 📌 STEP 1 — Get Dashboard Count
TestObject dashboardCount4 = new TestObject('Dashboard_Count_NotCompletedNotLoggedIn')
dashboardCount4.addProperty('xpath', ConditionType.EQUALS, "(//h5[@class='MuiTypography-root MuiTypography-h5 css-ybxjtw'])[4]")

String dashboardCountText4 = WebUI.getText(dashboardCount4).trim()
dashboardCountText4 = dashboardCountText4.replace(",", "")   // remove comma if present
int dashboardCount4Int = dashboardCountText4.toInteger()

WebUI.comment("📌 Dashboard Count (Not Completed Not Logged In): " + dashboardCount4Int)

// 📌 STEP 2 — Open Tile
WebUI.click(findTestObject('landing page/Page_MyCareCoverage/p_Not Completed Not Logged In'))
WebUI.delay(3)

// 📌 STEP 3 — Read Pagination Count
TestObject paginationCount4 = new TestObject('Pagination_Count_NotCompletedNotLoggedIn')
paginationCount4.addProperty('xpath', ConditionType.EQUALS, "//p[contains(@class,'MuiTablePagination-displayedRows')]")

String paginationText4 = WebUI.getText(paginationCount4).trim()
// Format like:  "1–100 of 173"  → extract after "of"
String tableCountStr4 = paginationText4.substring(paginationText4.lastIndexOf("of") + 2).trim()
tableCountStr4 = tableCountStr4.replace(",", "")   // remove commas
int tableCount4 = tableCountStr4.toInteger()

WebUI.comment("📌 Table Count (Not Completed Not Logged In): " + tableCount4)

// 📌 STEP 4 — Compare Counts
if (dashboardCount4Int == tableCount4) {
	WebUI.comment("✅ Count Matched: Dashboard = Page (" + dashboardCount4Int + ")")
} else {
	WebUI.comment("❌ Count Mismatch: Dashboard = " + dashboardCount4Int + " but Page = " + tableCount4)
	WebUI.verifyEqual(dashboardCount4Int, tableCount4, FailureHandling.STOP_ON_FAILURE)
}

// 📌 STEP 5 — Verify Status Column
TestObject statusNoEvent = new TestObject('Status_NoEvent')
statusNoEvent.addProperty(
	'xpath',
	ConditionType.EQUALS,
	"//div[contains(@class,'MuiDataGrid-cell')]//*[normalize-space(text())='No Event']"
)

WebUI.waitForElementPresent(statusNoEvent, 15)
WebUI.verifyElementPresent(statusNoEvent, 5)

WebUI.comment('✅ Verified: Status = No Event for Not Completed Not Logged In')
