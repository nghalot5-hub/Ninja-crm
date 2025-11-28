package leads;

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
import object_Repository.LeadsPage;

@Listeners(listener_Utility.Listnere_Implementations.class)
public class LeadsTest extends BaseClass {
	@Test
	public void createLeadsTest() throws EncryptedDocumentException, IOException, InterruptedException {
		WebDriverUtility wdu = new WebDriverUtility(BaseClass.sdriver);
		wdu.waitForPageLoad();
		
		// Create campaign
		HomePage hp = new HomePage(BaseClass.sdriver);
		hp.getLeads().click();

		LeadsPage lp = new LeadsPage(BaseClass.sdriver);
		lp.getCreateLeadsBtn().click();

		FileUtility fUtil = new FileUtility();
		String LeadNameValue = fUtil.getStringDataFromExcelFile("Leads", 2, 0);
		WebElement LeadName = lp.getLeadNameField();
		LeadName.sendKeys(LeadNameValue);

		String LeadStatusValue = fUtil.getStringDataFromExcelFile("Leads", 2, 1);
		WebElement LeadStatus = lp.getLeadStatusField();
		LeadStatus.sendKeys(LeadStatusValue);

		String CompanyValue = fUtil.getStringDataFromExcelFile("Leads", 2, 2);
		WebElement Company = lp.getCompanyNameField();
		Company.sendKeys(CompanyValue);

		String LeadSourceValue = fUtil.getStringDataFromExcelFile("Leads", 2, 3);
		WebElement LeadSource = lp.getLeadSourceField();
		LeadSource.sendKeys(LeadSourceValue);

		String IndustryValue = fUtil.getStringDataFromExcelFile("Leads", 2, 4);
		WebElement Industry = lp.getIndustryField();
		Industry.sendKeys(IndustryValue);

		long PhoneValue = fUtil.getNumericDataFromExcelFile("Leads", 2, 5);
		WebElement Phone = lp.getPhoneField();
		Phone.sendKeys(String.valueOf(PhoneValue));

		String parentID = BaseClass.sdriver.getWindowHandle();

		WebElement CampaignPlusButton = lp.getCampaignPlusButton();
		CampaignPlusButton.click();

		Set<String> childId = BaseClass.sdriver.getWindowHandles();

		for (String i : childId) {
			BaseClass.sdriver.switchTo().window(i);
			System.out.println(BaseClass.sdriver.getCurrentUrl());
			if (BaseClass.sdriver.getCurrentUrl().contains("selectCampaign")) {
				Thread.sleep(2000);
				// perform task on switched window
				lp.getSelectBtn().click();
				Thread.sleep(2000);
				// BaseClass.sdriver.close();
			}
		}
		BaseClass.sdriver.switchTo().window(parentID);

		WebElement createLeadBtn_2 = lp.getCreateLeadBtn_2();
		createLeadBtn_2.click();

	}

}
