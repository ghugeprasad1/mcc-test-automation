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

// STEP 2: CLICK TILE
WebUI.click(findTestObject('Object Repository/MCC - PA Portal Add Landing Page/Page_MyCareCoverage/p_Submitted not Reviewed'))
WebUI.delay(2)

TestObject reviewedNo = new TestObject('Reviewed_No')

reviewedNo.addProperty('xpath', ConditionType.EQUALS, '//div[contains(@class,\'MuiDataGrid-cell\') and text()=\'No\']')

TestObject progressCompleted = new TestObject('Progress_Completed')

progressCompleted.addProperty('xpath', ConditionType.EQUALS, '//div[contains(@class,\'MuiDataGrid-cell\') and text()=\'Completed\']')

WebUI.verifyElementPresent(reviewedNo, 10, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementPresent(progressCompleted, 10, FailureHandling.STOP_ON_FAILURE)

// STEP 3: READ GRID PAGE COUNT
TestObject pageCountObj = new TestObject('Grid_Total_Count')
pageCountObj.addProperty('xpath', ConditionType.EQUALS, "//p[contains(@class,'MuiTablePagination-displayedRows')]")

String pageCountText = WebUI.getText(pageCountObj)
String totalString = pageCountText.substring(pageCountText.lastIndexOf("of") + 3).trim()
int pageTotalCount = Integer.parseInt(totalString)

WebUI.comment("📌 Page Total Count = " + pageTotalCount)

// STEP 4: MATCH COUNTS
WebUI.verifyEqual(dashboardCount, pageTotalCount)
WebUI.comment("✅ Dashboard count matches table total count")
