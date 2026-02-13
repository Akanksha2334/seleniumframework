package redhutechnology.Tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import redhutechnology.TestComponents.BaseTest;
import redhutechnology.pageObjects.CartPage;
import redhutechnology.pageObjects.CheckoutPage;
import redhutechnology.pageObjects.ConfirmationPage;
import redhutechnology.pageObjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {
	@Test(groups= {"ErrorHandling"})
	public void loginErrorValidation() {
		String productName = "ZARA COAT 3";
		landingPage.loginApplication("akanksha12@gmail.com", "Rani@799");

		AssertJUnit.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	}

	@Test
	public void productErrorValidation() throws IOException, InterruptedException {
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("akanksha12@gmail.com", "Rani@7999");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goTocartPage();
		Boolean match = cartPage.verifyProductDisplay("Zara coat33");
		Assert.assertFalse(match);

	}

}
