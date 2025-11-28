package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeadsPage {

	public LeadsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[normalize-space()='Create Lead']")
	private WebElement createLeadsBtn;

	public WebElement getCreateLeadsBtn() {
		return createLeadsBtn;
	}

	@FindBy(name = "name")
	private WebElement leadNameField;

	public WebElement getLeadNameField() {
		return leadNameField;
	}

	@FindBy(name = "leadStatus")
	private WebElement leadStatusField;

	public WebElement getLeadStatusField() {
		return leadStatusField;
	}

	@FindBy(name = "company")
	private WebElement companyNameField;

	public WebElement getCompanyNameField() {
		return companyNameField;
	}

	@FindBy(name = "leadSource")
	private WebElement leadSourceField;

	public WebElement getLeadSourceField() {
		return leadSourceField;
	}
	
	@FindBy(name = "industry")
	private WebElement IndustryField;

	public WebElement getIndustryField() {
		return IndustryField;
	}
	
	@FindBy(name = "phone")
	private WebElement phoneField;

	public WebElement getPhoneField() {
		return phoneField;
	}
	

	@FindBy(xpath = "//div[@class='form-group']//div//button[@type='button']")
	private WebElement campaignPlusButton;

	public WebElement getCampaignPlusButton() {
		return campaignPlusButton;
	}

	@FindBy(xpath = "//tbody/tr[1]/td[7]/button[1]")
	private WebElement selectBtn;

	public WebElement getSelectBtn() {
		return selectBtn;
	}

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement createLeadBtn_2;

	public WebElement getCreateLeadBtn_2() {
		return createLeadBtn_2;
	}

}
