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

// ---------- TILE 3: Processing ----------
WebUI.comment('🔹 Verifying: Processing > Progress = Processing')

// 📌 STEP 1 — Get Dashboard Count
TestObject processingDashboardCount = new TestObject('Processing_Dashboard_Count')
processingDashboardCount.addProperty('xpath', ConditionType.EQUALS, "(//h5[@class='MuiTypography-root MuiTypography-h5 css-ybxjtw'])[3]")

String dashboardCountText3 = WebUI.getText(processingDashboardCount).trim()
int dashboardCount3 = dashboardCountText3.isInteger() ? dashboardCountText3.toInteger() : 0

WebUI.comment("📌 Dashboard Count (Processing): " + dashboardCount3)

// 📌 STEP 2 — Click Tile
WebUI.click(findTestObject('landing page/Page_MyCareCoverage/p_Processing'))
WebUI.delay(2)

// 📌 STEP 3 — Verify Table Pagination Count
TestObject paginationCount3 = new TestObject('Pagination_Count_Processing')
paginationCount3.addProperty('xpath', ConditionType.EQUALS, "//p[contains(@class,'MuiTablePagination-displayedRows')]")

String paginationText3 = WebUI.getText(paginationCount3).trim()

// Extract only the number after "of"
String tableCountStr3 = paginationText3.substring(paginationText3.lastIndexOf("of") + 2).trim()

// Remove commas like 1,100,450 → 1100450
tableCountStr3 = tableCountStr3.replace(",", "")

int tableCount3 = tableCountStr3.toInteger()

WebUI.comment("📌 Extracted Table Count: " + tableCount3)


WebUI.comment("📌 Table Count (Processing): " + tableCount3)

// 📌 STEP 4 — Compare Counts
if (dashboardCount3 == tableCount3) {
	WebUI.comment("✅ Count Matched: Dashboard = Page (" + dashboardCount3 + ")")
} else {
	WebUI.comment("❌ Count MISMATCH: Dashboard = " + dashboardCount3 + " but Page = " + tableCount3)
	WebUI.verifyEqual(dashboardCount3, tableCount3, FailureHandling.STOP_ON_FAILURE)
}

// 📌 STEP 5 — Verify Progress Column = Processing
TestObject progressProcessing = new TestObject('Progress_Processing')
progressProcessing.addProperty('xpath', ConditionType.EQUALS, "//div[contains(@class,'MuiDataGrid-cell') and text()='Processing']")

WebUI.verifyElementPresent(progressProcessing, 10)
WebUI.comment('✅ Verified: Progress=Processing for Processing tile')
