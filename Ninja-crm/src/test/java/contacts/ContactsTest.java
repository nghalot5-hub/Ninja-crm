package contacts;

import java.io.IOException;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_Utility.FileUtility;
import generic_Utility.JavaUtility;
import generic_Utility.WebDriverUtility;
import object_Repository.ContactsPage;
import object_Repository.HomePage;

@Listeners(listener_Utility.Listnere_Implementations.class)
public class ContactsTest extends BaseClass {
	@Test
	public void createContactsTest() throws EncryptedDocumentException, IOException, InterruptedException {
		WebDriverUtility wdu=new WebDriverUtility(BaseClass.sdriver);
		wdu.waitForPageLoad();
	// Create campaign
	HomePage hp = new HomePage(BaseClass.sdriver);
	hp.getContacts().click();
	
	ContactsPage cp1=new ContactsPage(BaseClass.sdriver);
	cp1.getCreateContactBtn().click();
	
	FileUtility fUtil = new FileUtility();
	String ContactNameValue=fUtil.getStringDataFromExcelFile("Contacts", 2, 0)+JavaUtility.generateRandomNum();
	String OrganizationNameValue=fUtil.getStringDataFromExcelFile("Contacts", 2, 1)+JavaUtility.generateRandomNum();

	WebElement ContactName = cp1.getContactNameField();
	ContactName.sendKeys(ContactNameValue);
	
	WebElement OrganizationName = cp1.getOrganizationNameField();
	OrganizationName.sendKeys(OrganizationNameValue);
	
	int MobileNameValue=fUtil.getNumericDataFromExcelFile("Contacts", 2, 2)+JavaUtility.generateRandomNum();
	WebElement MobileName =cp1.getMobileNameField();
	MobileName.sendKeys(String.valueOf(MobileNameValue));
	
	String TitleNameValue=fUtil.getStringDataFromExcelFile("Contacts", 2, 3);
	WebElement TitleName =cp1.getTitleNameField();
	TitleName.sendKeys(TitleNameValue);
	
	String parentID=BaseClass.sdriver.getWindowHandle();
	
	WebElement CampaignPlusButton = cp1.getCampaignPlusButton();
	CampaignPlusButton.click();
	
	Set<String> childId=BaseClass.sdriver.getWindowHandles();
	
	for(String i:childId) {
		BaseClass.sdriver.switchTo().window(i);
		System.out.println(BaseClass.sdriver.getCurrentUrl());
		if (BaseClass.sdriver.getCurrentUrl().contains("selectCampaign")) {
			Thread.sleep(2000);
			//perform task on switched window
			cp1.getSelectBtn().click();
			Thread.sleep(2000);
			//BaseClass.sdriver.close();
		}		
	}
	BaseClass.sdriver.switchTo().window(parentID);
	
	WebElement CreateContactBtn_2=cp1.getCreateContactBtn_2();
	CreateContactBtn_2.click();
	}
}
