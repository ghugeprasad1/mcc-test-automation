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

WebUI.comment("📌 Dashboard Count = " + dashboardCount)
// ---------- TILE 2: Submitted and Reviewed ----------
WebUI.comment('🔹 Verifying: Submitted and Reviewed > Reviewed = Yes, Progress = Completed')

// STEP 1: READ DASHBOARD COUNT BEFORE CLICKING TILE
TestObject tile2CountObj = new TestObject('Tile2_Count')
tile2CountObj.addProperty('xpath', ConditionType.EQUALS, "//p[text()='Submitted and Reviewed']/preceding::h5[1]")

WebUI.waitForElementVisible(tile2CountObj, 10)
String tile2DashboardCountText = WebUI.getText(tile2CountObj).trim()
int tile2DashboardCount = Integer.parseInt(tile2DashboardCountText)

WebUI.comment("📌 Dashboard Count (Submitted and Reviewed) = " + tile2DashboardCount)


// STEP 2: CLICK TILE
WebUI.click(findTestObject('Object Repository/MCC - PA Portal Add Landing Page/Page_MyCareCoverage/p_Submitted and Reviewed'))
WebUI.delay(2)


// STEP 3: READ PAGE GRID COUNT
TestObject gridCountObj2 = new TestObject('Grid_Total_Count_Tile2')
gridCountObj2.addProperty('xpath', ConditionType.EQUALS, "//p[contains(@class,'MuiTablePagination-displayedRows')]")

String gridText2 = WebUI.getText(gridCountObj2)
String totalString2 = gridText2.substring(gridText2.lastIndexOf("of") + 3).trim()
int gridTotalCount2 = Integer.parseInt(totalString2)

WebUI.comment("📌 Page Total Count = " + gridTotalCount2)


// STEP 4: MATCH COUNTS
WebUI.verifyEqual(tile2DashboardCount, gridTotalCount2)
WebUI.comment("✅ Dashboard count matches table count for Submitted and Reviewed")


// STEP 5: VERIFY Reviewed = Yes
TestObject reviewedYes = new TestObject('Reviewed_Yes')
reviewedYes.addProperty('xpath', ConditionType.EQUALS,
        "//div[contains(@class,'MuiDataGrid-cell') and text()='Yes']")

WebUI.verifyElementPresent(reviewedYes, 10, FailureHandling.STOP_ON_FAILURE)


// STEP 6: VERIFY Progress = Completed (reuse same object from Tile 1)
TestObject progressCompleted = new TestObject('Progress_Completed')
progressCompleted.addProperty('xpath', ConditionType.EQUALS,
        "//div[contains(@class,'MuiDataGrid-cell') and text()='Completed']")

WebUI.verifyElementPresent(progressCompleted, 10, FailureHandling.STOP_ON_FAILURE)

WebUI.comment('✅ Verified: Reviewed=Yes and Progress=Completed for Submitted and Reviewed')

