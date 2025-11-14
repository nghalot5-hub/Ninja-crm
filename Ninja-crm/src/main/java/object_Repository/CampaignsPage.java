package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignsPage {

	public CampaignsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Create Campaign")
	private WebElement createCampaign;

	public WebElement getCreateCampaign() {
		return createCampaign;
	}

	@FindBy(name = "campaignName")
	private WebElement campaignName;

	public WebElement getCampaignName() {
		return campaignName;
	}

	@FindBy(name = "targetSize")
	private WebElement targetSize;

	public WebElement getTargetSize() {
		return targetSize;
	}

	@FindBy(name = "Create Campaign")
	private WebElement createCampaignButton;

	public WebElement getCreateCampaignButton() {
		return createCampaignButton;
	}
}
