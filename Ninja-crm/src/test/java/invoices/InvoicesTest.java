package invoices;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base_Utility.BaseClass;
import generic_Utility.WebDriverUtility;
import object_Repository.HomePage;

@Listeners(listener_Utility.Listnere_Implementations.class)
public class InvoicesTest extends BaseClass {

	@Test
	public void createInvoicesTest() {
		WebDriverUtility wdu=new WebDriverUtility(BaseClass.sdriver);
		wdu.waitForPageLoad();
	
		HomePage hp=new HomePage(BaseClass.sdriver);
		
		
		
		
		
	}
}
