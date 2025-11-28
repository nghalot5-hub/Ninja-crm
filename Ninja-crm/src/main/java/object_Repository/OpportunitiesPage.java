package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class OpportunitiesPage {

	public OpportunitiesPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[normalize-space()='Create Opportunity']")
	private WebElement createOpportunityBtn;

	public WebElement getCreateOpportunityBtn() {
		return createOpportunityBtn;
	}

	@FindBy(name = "opportunityName")
	private WebElement opportunityNameField;

	public WebElement getOpportunityNameField() {
		return opportunityNameField;
	}

	@FindBy(name = "nextStep")
	private WebElement nextStepField;

	public WebElement getNextStepField() {
		return nextStepField;
	}

	@FindBy(name = "salesStage")
	private WebElement salesStageField;

	public WebElement getSalesStageField() {
		return salesStageField;
	}

	@FindBy(name = "amount")
	private WebElement amountField;

	public WebElement getAmountField() {
		return amountField;
	}

	@FindBy(name = "businessType")
	private WebElement businessTypeField;

	public WebElement getbBusinessTypeField() {
		return businessTypeField;
	}

	@FindBy(xpath = "//div[@class='form-group']//div//button[@type='button']")
	private WebElement leadPlusButton;

	public WebElement getLeadPlusButton() {
		return leadPlusButton;
	}

	@FindBy(xpath = "//tbody/tr[1]/td[8]/button[1]")
	private WebElement selectBtn;

	public WebElement getSelectBtn() {
		return selectBtn;
	}

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement createOpportunityBtn_2;

	public WebElement getCreateOpportunityBtn_2() {
		return createOpportunityBtn_2;
	}

}
