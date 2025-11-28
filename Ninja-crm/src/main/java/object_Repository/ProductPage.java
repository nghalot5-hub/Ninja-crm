package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	public ProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[normalize-space()='Add Product']")
	private WebElement addProductBtn;

	public WebElement getAddProductBtn() {
		return addProductBtn;
	}
	
	@FindBy(name = "productName")
	private WebElement productNameField;

	public WebElement getProductNameField() {
		return productNameField;
	}

	@FindBy(name = "quantity")
	private WebElement quantityField;

	public WebElement getQuantityField() {
		return quantityField;
	}

	@FindBy(name = "price")
	private WebElement priceField;

	public WebElement getPriceField() {
		return priceField;
	}

	@FindBy(xpath = "//select[@name='productCategory']")
	private WebElement selectCategoryField;

	public WebElement getSelectCategoryField() {
		return selectCategoryField;
	}

	@FindBy(name = "vendorId")
	private WebElement selectVendorField;

	public WebElement getSelectVendorField() {
		return selectVendorField;
	}

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement addBtn;

	public WebElement getAddBtn() {
		return addBtn;
	}

}
