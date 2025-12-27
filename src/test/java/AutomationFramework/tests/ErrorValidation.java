package AutomationFramework.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import AutomationFramework.TestComponents.BaseTest;
import AutomationFramework.TestComponents.Retry;
import AutomationFramework.pageobjects.CartPage;
import AutomationFramework.pageobjects.ProductCatalogue;

public class ErrorValidation extends BaseTest{
	
	@Test (groups= {"ErrorVal"}, retryAnalyzer=Retry.class)//retry attribute
	public void loginError() throws IOException 
	{
		ProductCatalogue productCatalogue = landingPage.loginApp("learnAutomation@gmail.com", "wrongpass25@");
		Assert.assertEquals("fail it purposly: Incorrect email or password.", landingPage.getErrorMessage());
	}
	
	@Test
	public void productError() throws IOException 
	{
		String Name = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApp("learnAutomation@gmail.com", "NewLearning25@");
		List<WebElement>products = productCatalogue.getProductList(); //return products list using getProductList method
		productCatalogue.addProductCart(Name);
		CartPage cartPage = productCatalogue.goToCartPage();// or from child: productCatalogue class
		Boolean match = cartPage.verifyProductDisplay("ZZZARA COAT 3");
		Assert.assertFalse(match);
	}

}


