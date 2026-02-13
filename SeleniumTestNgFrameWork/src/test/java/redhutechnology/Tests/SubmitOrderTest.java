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
import redhutechnology.pageObjects.LandingPage;
import redhutechnology.pageObjects.OrderPage;
import redhutechnology.pageObjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	
	String productName = "ZARA COAT 3";
	@Test
	public void submitOrder() throws IOException, InterruptedException {
		
		// TODO Auto-generated method stub

		ProductCatalogue productCatalogue = landingPage.loginApplication("akanksha12@gmail.com", "Rani@7999");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goTocartPage();

		Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		// checkoutPage.cvv("7894");
		// checkoutPage.cardName("Akanksha");
		checkoutPage.selectCityAndClickOnIt();
		ConfirmationPage confirmationPage = checkoutPage.clickOnPlaceOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}
	@Test(dependsOnMethods = {"submitOrder"})
	public void orderHistoryTest() {
		ProductCatalogue productCatalogue=landingPage.loginApplication("akanksha12@gmail.com","Rani@7999");
		OrderPage orderPage=productCatalogue.goToOrderPage();
	Assert.assertTrue(orderPage.verifyOrderDisplay(productName));	
	}
	
	
	
}
