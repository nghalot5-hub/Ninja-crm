package campaigns;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_Utility.FileUtility;
import generic_Utility.JavaUtility;
import generic_Utility.WebDriverUtility;
import object_Repository.CampaignsPage;
import object_Repository.HomePage;

@Listeners(listener_Utility.Listnere_Implementations.class)
public class CampaignsTest extends BaseClass {

	@Test
	public void createCampaignsTest() throws EncryptedDocumentException, IOException {
		
		WebDriverUtility wdu=new WebDriverUtility(BaseClass.sdriver);
		wdu.waitForPageLoad();
		
		// Create campaign
		HomePage hp = new HomePage(BaseClass.sdriver);
		hp.getCampaigns().click();

		CampaignsPage cp = new CampaignsPage(BaseClass.sdriver);
		cp.getCreateCampaignBtn().click();

		FileUtility fUtil = new FileUtility();
		String CampaignsNameValue = fUtil.getStringDataFromExcelFile("Campaigns", 4, 0)+ JavaUtility.generateRandomNum();
		int targetSizeValue = fUtil.getNumericDataFromExcelFile("Campaigns", 2, 1);

		WebElement CampaignName = cp.getCampaignNameField();
		CampaignName.sendKeys(CampaignsNameValue);

		WebElement TargetSize = cp.getTargetSizeField();
		TargetSize.sendKeys(String.valueOf(targetSizeValue));

		cp.getCreateCampaignButton().click();
		
		WebDriverWait wait = new WebDriverWait(sdriver, Duration.ofSeconds(15));
	    By toastLocator = By.className("Toastify__toast-body");
	    WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));
	    String actualText = toast.getText();
        System.out.println("Toast text: " + actualText);
        Assert.assertEquals(actualText, "Campaign sds Successfully Added");
	    
//		VerifyCampaignsPage vcp=new VerifyCampaignsPage(BaseClass.sdriver);		
//		String actCampaignName=vcp.getActualCampaignName();
//		Assert.assertEquals(createdCampaign1, CampaignsNameValue);
		
	}

}
