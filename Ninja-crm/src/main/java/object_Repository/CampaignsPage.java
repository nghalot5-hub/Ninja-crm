package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignsPage {

	public CampaignsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@class=\"btn btn-info\"]")
	private WebElement createCampaignBtn;

	public WebElement getCreateCampaignBtn() {
		return createCampaignBtn;
	}

	@FindBy(name = "campaignName")
	private WebElement campaignNameField;

	public WebElement getCampaignNameField() {
		return campaignNameField;
	}

	@FindBy(name = "targetSize")
	private WebElement targetSizeField;

	public WebElement getTargetSizeField() {
		return targetSizeField;
	}

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement createCampaignBtn2;

	public WebElement getCreateCampaignButton() {
		return createCampaignBtn2;
	}
	
}
