package redhutechnology.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import redhutechnology.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
WebDriver driver;
public LandingPage(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

//WebElement userEmail=driver.findElement(By.id("userEmail"));
//pageFactory

@FindBy(id="userEmail")
WebElement userEmail;

@FindBy(xpath="//div[@aria-label='Incorrect email or password.']")
WebElement errorMessage;

@FindBy(id="userPassword")
WebElement userPassword;

@FindBy(id="login")
WebElement submit;

public ProductCatalogue loginApplication(String email,String pass) {
	userEmail.sendKeys(email);
	userPassword.sendKeys(pass);
	submit.click();
	ProductCatalogue productCatalogue = new ProductCatalogue(driver);
return productCatalogue;
}

public void goTo() {
	driver.get("https://rahulshettyacademy.com/client");
}
public String getErrorMessage() {
	waitForWebElementToAppear(errorMessage);
	return errorMessage.getText();
}
}
