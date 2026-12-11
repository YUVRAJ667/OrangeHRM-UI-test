package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void validUserCanLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(username(), password());

		Assert.assertTrue(loginPage.isDashboardDisplayed(),"Expected successful login to navigate to the Dashboard.");

	}

	@Test
	public void invalidPasswordIsRejected() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(username(), "DefinitelyWrongPassword123!");

		String error = loginPage.getLoginError();
		Assert.assertFalse(error.isBlank(), "Expected a visible login error for an invalid password.");
		Assert.assertFalse(driver.getCurrentUrl().contains("/dashboard"),
				"User with an invalid password must not reach the Dashboard.");
	}

	@Test
	public void invalidPasswordIsRejected1() {

		LoginPage loginPage = new LoginPage(driver);

		loginPage.login("Admin", "wrong@123");

		String actualError = loginPage.getLoginError();

		Assert.assertEquals(actualError,"Invalid credentials");

		Assert.assertFalse(loginPage.isDashboardDisplayed());
	}}
