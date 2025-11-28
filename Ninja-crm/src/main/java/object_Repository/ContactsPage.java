package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {

	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[normalize-space()='Create Contact']")
	private WebElement createContactBtn;

	public WebElement getCreateContactBtn() {
		return createContactBtn;
	}

	@FindBy(name = "contactName")
	private WebElement contactNameField;

	public WebElement getContactNameField() {
		return contactNameField;
	}

	@FindBy(name = "organizationName")
	private WebElement organizationNameField;

	public WebElement getOrganizationNameField() {
		return organizationNameField;
	}

	@FindBy(name = "mobile")
	private WebElement mobileNameField;

	public WebElement getMobileNameField() {
		return mobileNameField;
	}

	@FindBy(name = "title")
	private WebElement titleNameField;

	public WebElement getTitleNameField() {
		return titleNameField;
	}

	@FindBy(xpath = "//div[@class='form-group']//div//button[@type='button']")
	private WebElement campaignPlusButton;

	public WebElement getCampaignPlusButton() {
		return campaignPlusButton;
	}

	@FindBy(xpath = "//tbody//tr[1]//td[7]//button[@class=\"select-btn\"]")
	private WebElement selectBtn;

	public WebElement getSelectBtn() {
		return selectBtn;
	}

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement createContactBtn_2;

	public WebElement getCreateContactBtn_2() {
		return createContactBtn_2;
	}

}
