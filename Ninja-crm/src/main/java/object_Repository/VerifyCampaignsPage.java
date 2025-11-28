package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VerifyCampaignsPage {
	public VerifyCampaignsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//td[normalize-space()='Nidhi']")
	private String actualCampaignName;

	public String getActualCampaignName() {
		return actualCampaignName;
	}

}
