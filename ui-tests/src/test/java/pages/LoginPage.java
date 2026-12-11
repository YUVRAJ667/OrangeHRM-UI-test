
package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	private WebDriver driver;
	private WebDriverWait wait;

	// Page Factory - XPath Locators

	@FindBy(xpath = "//input[@name='username']")
	private WebElement usernameInput;

	@FindBy(xpath = "//input[@name='password']")
	private WebElement passwordInput;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginButton;

	@FindBy(xpath = "//*[contains(@class,'oxd-alert-content-text')]")
	private WebElement loginError;

	@FindBy(xpath = "//*[contains(@class,'oxd-input-field-error-message')]")
	private List<WebElement> requiredMessages;

	// Constructor
	public LoginPage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		PageFactory.initElements(driver, this);
	}

	// Open Login Page
	public void open(String url) {

		driver.get(url);

		wait.until(ExpectedConditions.visibilityOf(usernameInput));
	}

	// Enter Username
	public void enterUsername(String username) {

		wait.until(ExpectedConditions.visibilityOf(usernameInput));

		usernameInput.clear();

		if (username != null && !username.isEmpty()) {
			usernameInput.sendKeys(username);
		}
	}

	// Enter Password
	public void enterPassword(String password) {

		wait.until(ExpectedConditions.visibilityOf(passwordInput));

		passwordInput.clear();

		if (password != null && !password.isEmpty()) {
			passwordInput.sendKeys(password);
		}
	}

	// Click Login Button
	public void clickLogin() {

		wait.until(ExpectedConditions.elementToBeClickable(loginButton));

		loginButton.click();
	}

	// Login with Credentials
	public void login(String username, String password) {

		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}

	// Verify Dashboard
	public boolean isDashboardDisplayed() {

		try {
			wait.until(ExpectedConditions.urlContains("/dashboard"));
			return driver.getCurrentUrl().contains("/dashboard");

		} catch (org.openqa.selenium.TimeoutException e) {
			return false;
		}
	}

	// Get Login Error Message
	public String getLoginError() {

		return wait.until(ExpectedConditions.visibilityOf(loginError))
				.getText();
	}

	// Get Required Field Validation Count
	public int getRequiredMessageCount() {

		wait.until(ExpectedConditions.visibilityOfAllElements(requiredMessages));

		return requiredMessages.size();
	}
}
