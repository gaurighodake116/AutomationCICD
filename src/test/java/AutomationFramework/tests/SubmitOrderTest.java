package AutomationFramework.tests;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import AbstractComponents.AbstractComponent;
import AutomationFramework.TestComponents.BaseTest;
import AutomationFramework.pageobjects.CartPage;
import AutomationFramework.pageobjects.CheckOutPage;
import AutomationFramework.pageobjects.ConfirmPage;
import AutomationFramework.pageobjects.LandingPage;
import AutomationFramework.pageobjects.OrdersPage;
import AutomationFramework.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest{
	String productName = "ZARA COAT 3";
	
	//data provided using dataProvider from method getData
	@Test(dataProvider="getData", groups= {"Purchase"})
	public void submitOrderTest(HashMap<String,String> input) throws IOException 
	{
//		LandingPage landingPage = launchApplication(); --> this step removed, @BeforeMethod annotation added so this will execute before all methods
		ProductCatalogue productCatalogue = landingPage.loginApp(input.get("email"), input.get("password"));
		List<WebElement>products = productCatalogue.getProductList(); //return products list using getProductList method
		productCatalogue.addProductCart(input.get("product"));
		
		//-> go to "cart" Header: call goToCartPage() method, by calling AbstractComponent(parent) or productCatalogue(child) class also
//		AbstractComponent abstractComponent = new AbstractComponent(driver);
//		abstractComponent.goToCartPage();//from parent: AbstractComponent class
		CartPage cartPage = productCatalogue.goToCartPage();// or from child: productCatalogue class
		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		//validation: (should go in test case only not in page class). Assertion should not go in page object file
		Assert.assertTrue(match);//if boolean return true, assert condition passes else test fails here
		CheckOutPage checkOutPage = cartPage.goToCheckout();
		checkOutPage.selectCountry("india");
		ConfirmPage confirmPage = checkOutPage.clickSubmitButton();
		String confirmMessage = confirmPage.getConfirmMessage();
		System.out.println(confirmMessage);//print confirmMessage
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));// confirm if the text appeared after order placed successfully 
		
	}

	@Test(dependsOnMethods = {"submitOrderTest"})
	public void orderHistoryTest()
	{
		//To verify "ZARA COAT 3" is displaying in orders page
		ProductCatalogue productCatalogue = landingPage.loginApp("learnAutomation@gmail.com", "NewLearning25@");
		OrdersPage ordersPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));

	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		// json file to send data: 
		// getJsonDataToMap()method: read json convert to string and convert string to HashMap 
		List<HashMap<String, String>> data = getJsonDataToMap("\\src\\test\\java\\AutomationFramework\\data\\PurchaseOrderData.json");
		return new Object [][] {{data.get(0)},{data.get(1)}};
		
		// --> HashMap to send data
//		HashMap<Object, Object> map = new HashMap<Object, Object>();
//		map.put("email", "learnAutomation@gmail.com");
//		map.put("password", "NewLearning25@");
//		map.put("product", "ZARA COAT 3");
//		HashMap<Object, Object> map1 = new HashMap<Object, Object>();
//		map1.put("email", "automation2@gmail.com");
//		map1.put("password", "NewLearning25@");
//		map1.put("product", "ADIDAS ORIGINAL");
//		return new Object [][] {{map},{map1}};


//		// --> Array to send data 
//		return new Object[][] {
//	    {"learnAutomation@gmail.com", "NewLearning25@", "ZARA COAT 3"},
//	    {"automation2@gmail.com", "NewLearning25@", "ADIDAS ORIGINAL"}
//		};
//		}
	
}
}


