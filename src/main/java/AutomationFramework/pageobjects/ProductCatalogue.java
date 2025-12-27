package AutomationFramework.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
	WebDriver driver;

	public ProductCatalogue (WebDriver driver)
	{
		super(driver);//send driver to its parent class using super keyword, by creating constructor in parent to catch this variable
		
		// --> Initialization
		// --> constructor: first method to execute in a class before anything happen. 	
		this.driver = driver;//driver assigning to local variable
		PageFactory.initElements(driver, this); // trigger initializing of all elements. takes this driver as argument, and uses this driver to initialize.
	}
	// --> Locator declaration
	// --> Grab all products into list

	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	//No webElement so can't write below in page Factory
	By productBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	
	
	public List<WebElement> getProductList() 
	{
		waitForElementToAppear(productBy);
		return products;	
	}
	
	public WebElement getProductName(String productName) 
	{
		// call getProductList()method to get products from productList, then stream and filter
		WebElement prod = getProductList().stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	public void addProductCart(String productName)
	{
		WebElement prod = getProductName(productName);//get productName after stream,filtering which we need to add to cart
		//can't apply pageFactory within WebElement.findElement so use "By locator" and declare locator at start: addToCart
		prod.findElement(addToCart).click();// and click on desired product 
		waitForElementToAppear(toastMessage);//wait until AddedToCart message appears
		waitForElementToDisappear(spinner);//wait until animating loading icon disappears

	}
	
	}
