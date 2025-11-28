package opportunities;

import java.io.IOException;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_Utility.FileUtility;
import generic_Utility.WebDriverUtility;
import object_Repository.HomePage;
import object_Repository.OpportunitiesPage;

@Listeners(listener_Utility.Listnere_Implementations.class)
public class OpportunitiesTest extends BaseClass {
	@Test
	public void createOpportunitiesTest() throws EncryptedDocumentException, IOException, InterruptedException {
		WebDriverUtility wdu = new WebDriverUtility(BaseClass.sdriver);
		wdu.waitForPageLoad();

		HomePage hp = new HomePage(BaseClass.sdriver);
		hp.getOpportunities().click();

		OpportunitiesPage op = new OpportunitiesPage(BaseClass.sdriver);
		op.getCreateOpportunityBtn().click();

		FileUtility fUtil = new FileUtility();

		String opportunityNameValue = fUtil.getStringDataFromExcelFile("Opportunity", 2, 0);
		WebElement opportunityName = op.getOpportunityNameField();
		opportunityName.sendKeys(opportunityNameValue);

		String nextStepValue = fUtil.getStringDataFromExcelFile("Opportunity", 2, 1);
		WebElement nextStep = op.getNextStepField();
		nextStep.sendKeys(nextStepValue);

		String salesStageValue = fUtil.getStringDataFromExcelFile("Opportunity", 2, 2);
		WebElement salesStage = op.getSalesStageField();
		salesStage.sendKeys(salesStageValue);

		int amountValue = fUtil.getNumericDataFromExcelFile("Opportunity", 2, 3);
		WebElement amount = op.getNextStepField();
		amount.sendKeys(String.valueOf(amountValue));

		String businessTypeValue = fUtil.getStringDataFromExcelFile("Opportunity", 2, 4);
		WebElement businessType = op.getbBusinessTypeField();
		businessType.sendKeys(businessTypeValue);

		String parentId = BaseClass.sdriver.getWindowHandle();

		WebElement leadPlusButton = op.getLeadPlusButton();
		leadPlusButton.click();

		Set<String> childId = BaseClass.sdriver.getWindowHandles();

		for (String i : childId) {
			BaseClass.sdriver.switchTo().window(i);
			System.out.println(BaseClass.sdriver.getCurrentUrl());
			if (BaseClass.sdriver.getCurrentUrl().contains("selectLead")) {
				Thread.sleep(2000);
				op.getSelectBtn().click();
				Thread.sleep(2000);
			}
		}
		BaseClass.sdriver.switchTo().window(parentId);

		WebElement createOpportunityBtn_2 = op.getCreateOpportunityBtn_2();
		createOpportunityBtn_2.click();
		
	}
}
