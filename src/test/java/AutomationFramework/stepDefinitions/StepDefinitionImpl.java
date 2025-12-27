package AutomationFramework.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import AutomationFramework.TestComponents.BaseTest;
import AutomationFramework.pageobjects.CartPage;
import AutomationFramework.pageobjects.CheckOutPage;
import AutomationFramework.pageobjects.ConfirmPage;
import AutomationFramework.pageobjects.LandingPage;
import AutomationFramework.pageobjects.ProductCatalogue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest{
	//declare class objects globally
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public CheckOutPage checkOutPage;
	public ConfirmPage confirmPage;
	
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage = launchApplication();
	}
	
	@Given ("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password)
	{
		productCatalogue = landingPage.loginApp(username, password);
	}

	@When ("^I add product (.+) to cart$")
	public void i_add_product_to_cart(String productName)
	{
		List<WebElement>products = productCatalogue.getProductList(); //return products list using getProductList method
		productCatalogue.addProductCart(productName);
	}
	
	@When ("^Checkout (.+) and submit the order$")
	public void Checkout_and_submit_order(String productName)
	{
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		checkOutPage = cartPage.goToCheckout();
		checkOutPage.selectCountry("india");
		confirmPage = checkOutPage.clickSubmitButton();
	}

	@Then("{string} message is displayed on confirmation page")
	public void message_displayed_confirmationpage(String string)
	{
	String confirmMessage = confirmPage.getConfirmMessage();
	System.out.println(confirmMessage);//print confirmMessage
	Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));// confirm if the text appeared after order placed successfully 
	driver.close();
	}
	
	@Then("{string} Error message is displayed")
	public void error_message_displayed(String strArg1)
	{
		Assert.assertEquals(strArg1, landingPage.getErrorMessage());
		driver.close();
	}
	
	
	
}

