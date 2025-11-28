package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class QuotesPage {

	public QuotesPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[normalize-space()='Create Quote']")
	private WebElement createQuoteBtn;

	public WebElement getCreateQuoteBtn() {
		return createQuoteBtn;
	}

	@FindBy(name = "quoteStage")
	private WebElement quoteStageField;

	public WebElement getQuoteStageField() {
		return quoteStageField;
	}

	@FindBy(name = "subject")
	private WebElement subjectField;

	public WebElement getSubjectField() {
		return subjectField;
	}

	@FindBy(xpath = "//div[@class='form-column']//div[2]//div[1]//button[1]")
	private WebElement opportunityPlusBtn;

	public WebElement getOpportunityPlusBtn() {
		return opportunityPlusBtn;
	}

	@FindBy(xpath = "//tbody/tr[1]/td[7]/button[1]")
	private WebElement selectBtn_1;

	public WebElement getSelectBtn_1() {
		return selectBtn_1;
	}

	@FindBy(xpath = "//input[@name='validTill']")
	private WebElement validTillField;

	public WebElement getValidTillField() {
		return validTillField;
	}

	@FindBy(xpath = "//div[3]//div[1]//button[1]//*[name()='svg']")
	private WebElement contactPlusBtn;

	public WebElement getContactPlusBtn() {
		return contactPlusBtn;
	}

	// Billing

	@FindBy(xpath = "//div[@class='form-container']//div[3]//div[1]//textarea[1]")
	private WebElement billingAddressField;

	public WebElement getBillingAddressField() {
		return billingAddressField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div[1]//div[2]//input[@name=\"poBox\"]")
	private WebElement billingPOBoxField;

	public WebElement getBillingPOBoxField() {
		return billingPOBoxField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div[1]//div[3]//input[@name='city']")
	private WebElement billingCityField;

	public WebElement getBillingCityField() {
		return billingCityField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div[1]//div[4]//input[@name='state']")
	private WebElement billingStateField;

	public WebElement getBillingStateField() {
		return billingStateField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div[1]//div[5]//input[@name='postalCode']")
	private WebElement billingPostalCodeField;

	public WebElement getBillingPostalCodeField() {
		return billingPostalCodeField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div[1]//div[6]//input[@name='country']")
	private WebElement billingCountryField;

	public WebElement getBillingCountryField() {
		return billingCountryField;
	}

	// Shipping

	@FindBy(xpath = "//div[@class='form-container']//div//div[2]//div[1]//textarea[1]")
	private WebElement shippingAddressField;

	public WebElement getShippingAddressField() {
		return shippingAddressField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div//div[2]//div[2]")
	private WebElement shippingPOBoxField;

	public WebElement getBShippingPOBoxField() {
		return shippingPOBoxField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div//div[2]//div[3]")
	private WebElement shippingCityField;

	public WebElement getShippingCityField() {
		return shippingCityField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div//div[2]//div[4]")
	private WebElement shippingStateField;

	public WebElement getShippingStateField() {
		return shippingStateField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div//div[2]//div[5]")
	private WebElement shippingPostalCodeField;

	public WebElement getShippingPostalCodeField() {
		return shippingPostalCodeField;
	}

	@FindBy(xpath = "//div[@class='form-container']//div//div[2]//div[6]")
	private WebElement shippingCountryField;

	public WebElement getShippingCountryField() {
		return shippingCountryField;
	}
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement createQuoteBtn_2;

	public WebElement getCreateQuoteBtn_2() {
		return createQuoteBtn_2;
	}

}
