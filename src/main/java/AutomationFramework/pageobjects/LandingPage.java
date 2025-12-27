package AutomationFramework.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	WebDriver driver;

	public LandingPage (WebDriver driver)
	{
		super(driver);//send driver to its parent class using super keyword, by creating constructor in parent to catch this variable
		
		// --> Initialization
		// --> constructor: first method to execute in a class before anything happen. 
		this.driver = driver;//driver assigning to local variable
		PageFactory.initElements(driver, this); // trigger initializing of all elements. takes this driver as argument, and uses this driver to initialize.
	}
	// --> Locator declaration
	// WebElement userEmail = driver.findElement(By.id("userEmail"));
	// --> writing same step using page factory:
	@FindBy(id="userEmail") 
	WebElement Email;
	
	@FindBy(id="userPassword") 
	WebElement Password;
	
	@FindBy(id="login") 
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']") 
	WebElement loginError;
	
	public ProductCatalogue loginApp(String email, String password) 
	{
		Email.sendKeys(email);
		Password.sendKeys(password);
		submit.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
	}
	
	public void goTo() 
	{
		// Go to landing page: login page
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	public String getErrorMessage()
	{
		waitForWebElementToAppear(loginError);
		return loginError.getText();
	}
}
