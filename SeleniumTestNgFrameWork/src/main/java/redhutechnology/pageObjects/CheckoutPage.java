package redhutechnology.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import redhutechnology.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement countryDD;
	
	@FindBy(xpath="//input[@placeholder='Select Country']/../section/button[2]")
	WebElement selectIndia;
	
	@FindBy(className="action__submit")
	WebElement placeOrderBtn;
	
	public void selectCityAndClickOnIt() {
		countryDD.sendKeys("india");
		selectIndia.click();
		
		}
	
	public ConfirmationPage clickOnPlaceOrder() {
		placeOrderBtn.click();
		return new ConfirmationPage(driver);
	}
	
	/*@FindBy(xpath="(//input[@class='input txt'])[2])")
	WebElement cardName;
	
	@FindBy(xpath="//input[@class='input txt']")
	WebElement cvv;

	@FindBy(css=".action_submit")
	WebElement submit;
	
	@FindBy(css="placeholder='select Country']")
	WebElement country;
	
	@FindBy(xpath="//button[contains(@class,'ta-item)])[2]")
	WebElement selectCountry;
	
	By results=By.cssSelector(".ta-results");
	
	public void selectCountry(String countryName) {
		Actions a=new Actions(driver);
		a.sendKeys(country,countryName).build().perform();
		waitForElementToAppear(results);
		selectCountry.click();
		
	}
	
	public void cvv(String pass) {
		cvv.sendKeys(pass);
	}
	
	public void cardName(String name) {
		System.out.println(cardName.isEnabled());
		System.out.println(cardName.isDisplayed());
		cardName.sendKeys(name);
		
	}
	public ConfirmationPage submitOrder() {
		submit.click();
		return new ConfirmationPage(driver);
	}*/

}
