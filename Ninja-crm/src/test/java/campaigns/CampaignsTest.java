package campaigns;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_Utility.FileUtility;
import generic_Utility.JavaUtility;
import object_Repository.CampaignsPage;
import object_Repository.HomePage;

public class CampaignsTest extends BaseClass {
	
	@Test
	public void createCampaignsTest() throws EncryptedDocumentException, IOException {
		//Create campaign
		HomePage hp=new HomePage(BaseClass.sdriver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.switchTo().alert().accept();
		
		hp.getCampaigns().click();
		
		CampaignsPage cp=new CampaignsPage(BaseClass.sdriver);
		cp.getCreateCampaign().click();
		
		FileUtility fUtil = new FileUtility();
		String  CampaignsNameValue= fUtil.getStringDataFromExcelFile("Campaigns", 2, 0) + JavaUtility.generateRandomNum();  
		
		WebElement CampaignName=cp.getCampaignName(); 
		CampaignName.sendKeys(CampaignsNameValue);
		
		cp.getCreateCampaignButton().click();
	}
	

}
