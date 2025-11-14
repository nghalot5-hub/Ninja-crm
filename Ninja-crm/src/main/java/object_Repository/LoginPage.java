package object_Repository;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_Utility.FileUtility;

public class LoginPage {

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "username")
	private WebElement username;

	@FindBy(name = "password")
	private WebElement password;

	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement loginButton;

	// getters
	public WebElement getUserName() {
		return username;

	}

	public WebElement getPassword() {
		return password;

	}

	public WebElement getLoginButton() {
		return loginButton;

	}

	public void login() throws IOException {
		FileUtility fUtil = new FileUtility();
		String USERNAME = fUtil.getDataFromPropertiesFile("username");
		String PASSWORD = fUtil.getDataFromPropertiesFile("password");
		username.sendKeys(USERNAME);
		password.sendKeys(PASSWORD);
		loginButton.click();
	}

}
