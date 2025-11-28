package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	// 1. Campaigns
	@FindBy(linkText = "Campaigns")
	private WebElement campaigns;

	public WebElement getCampaigns() {
		return campaigns;
	}

	// 2. Contacts
	@FindBy(linkText = "Contacts")
	private WebElement contacts;

	public WebElement getContacts() {
		return contacts;
	}

	// 3. Leads
	@FindBy(linkText = "Leads")
	private WebElement leads;

	public WebElement getLeads() {
		return leads;
	}

	// 4. Opportunities
	@FindBy(linkText = "Opportunities")
	private WebElement opportunities;

	public WebElement getOpportunities() {
		return opportunities;
	}

	// 5. Products
	@FindBy(linkText = "Products")
	private WebElement products;

	public WebElement getProducts() {
		return products;
	}

	// 6. Quotes
	@FindBy(linkText = "Quotes")
	private WebElement quotes;

	public WebElement getQuotes() {
		return quotes;
	}

	// 7. Purchase Order
	@FindBy(linkText = "Purchase Order")
	private WebElement purchaseOrder;

	public WebElement getPurchaseOrder() {
		return purchaseOrder;
	}

	// 8. Sales Order
	@FindBy(linkText = "Sales Order")
	private WebElement salesOrder;

	public WebElement getSalesOrder() {
		return salesOrder;
	}

	// 9. Invoices
	@FindBy(linkText = "Invoices")
	private WebElement invoices;

	public WebElement getInvoices() {
		return invoices;
	}

	@FindBy(css = "svg[data-icon=\"user\"]")
	private WebElement userIcon;

	public WebElement getUserIcon() {
		return userIcon;
	}

	// sign out
	@FindBy(xpath = "//div[@class='dropdown-item logout']")
	private WebElement logOut;

	public WebElement getLogOut() {
		return logOut;
	}

}
