package AutomationFramework.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class OrdersPage extends AbstractComponent {
	WebDriver driver;
	
	@FindBy(css="[routerlink*='myorders']") 
	WebElement orderHeader;
	
	@FindBy(css="tr td:nth-child(3)") 
	private List<WebElement> productNames;
	
	
	
	public OrdersPage (WebDriver driver) //constructor to catch driver variable
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public Boolean verifyOrderDisplay(String productName)
	{
		Boolean match = productNames.stream().anyMatch(product ->product.getText().equalsIgnoreCase(productName)); //check if cart contains product, string="Name", if yes return True else return false
		return match;
		
	}

}

//body > app-root > app-dashboard > app-sidebar > nav > ul > li:nth-child(3) > button