package products;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_Utility.FileUtility;
import generic_Utility.JavaUtility;
import generic_Utility.WebDriverUtility;
import object_Repository.HomePage;
import object_Repository.ProductPage;

@Listeners(listener_Utility.Listnere_Implementations.class)

public class ProductsTest extends BaseClass{
	
	@Test
	public void createProductsTest() throws EncryptedDocumentException, IOException {
		
		WebDriverUtility wdu=new WebDriverUtility(BaseClass.sdriver);
		wdu.waitForPageLoad();
		
		HomePage hp=new HomePage(BaseClass.sdriver);
		hp.getProducts().click();
		
		ProductPage pp=new ProductPage(BaseClass.sdriver);
		pp.getAddProductBtn().click();
		
		FileUtility fUtil = new FileUtility();

		String productNameValue = fUtil.getStringDataFromExcelFile("Products", 1, 0)+ JavaUtility.generateRandomNum();
		WebElement productName = pp.getProductNameField();
		productName.sendKeys(productNameValue);
		
		int quantityValue = fUtil.getNumericDataFromExcelFile("Products", 1, 1)+ JavaUtility.generateRandomNum();
		WebElement quantity = pp.getQuantityField();
		quantity.sendKeys(String.valueOf(quantityValue));
		
		int priceValue = fUtil.getNumericDataFromExcelFile("Products", 1, 2)+ JavaUtility.generateRandomNum();
		WebElement price = pp.getPriceField();
		price.sendKeys(String.valueOf(priceValue));
		
		WebElement selectVendor=pp.getSelectVendorField();
		wdu.select(selectVendor, 2);
		
		WebElement selectCategory=pp.getSelectCategoryField();
		wdu.select(selectCategory, 2);
		
		WebElement addBtn = pp.getAddBtn();
		addBtn.click();
		
		
		
	}

}
