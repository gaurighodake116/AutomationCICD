package AutomationFramework.tests;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import AutomationFramework.pageobjects.LandingPage;

public class StandAloneTest {

	public static void main(String[] args) {

		// Initialize WebDriver Manager
		WebDriverManager.chromedriver().setup();//chromedriver will be automatically downloaded in my system based on my current browser version	
		// Create WebDriver instance
		WebDriver driver = new ChromeDriver();
		
		String Name = "ZARA COAT 3";
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/client");
		//create object for LandingPage class
		LandingPage landingPage = new LandingPage(driver);
		
		driver.findElement(By.id("userEmail")).sendKeys("learnAutomation@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("NewLearning25@");
		driver.findElement(By.id("login")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		// --> Grab all products into list
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		// Itertae over products list using java stream
		WebElement prod = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(Name)).findFirst().orElse(null);//findFirst().orElse(null): if found multiple products with name "ZARA COAT 3" find first and else return null
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click(); //click on add to cart
		
		// --> wait until loading and added to cart popup message appears, and click on "cart" button
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));//wait until AddedToCart message appears
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));//wait until animating loading icon disappears
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		// --> Logic to verify items in the cart with Streams and Checkout
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProducts.stream().anyMatch(cartProduct ->cartProduct.getText().equalsIgnoreCase(Name)); //check if cart contains product, string="Name", if yes return True else return false
		Assert.assertTrue(match);//if boolean return true, assert condition passes else test fails here
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		// --> payment and purchasing order
		Actions a = new Actions(driver);
		// Enter keyword under Select Country and select value from dropdown
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"india").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
		
		// need to scroll down the page to click on place order button
		WebElement element = driver.findElement(By.cssSelector(".action__submit"));
		// scroll down using JavascriptExecutor
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		element.click();
		
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		System.out.println(confirmMessage);
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));// confirm if the text appeared after order placed successfully 
		driver.close();
		
		
		

		
		
		/*
		// 1. Option 1: for each loop
		// Step 1: Initialize the variable to store the matched product
		WebElement prod1 = null;
		// Step 2: Loop through each product WebElement
		for (WebElement product : products) {
		    // Step 3: Locate the product name element (<b> tag) inside the product
		    WebElement productNameElement = product.findElement(By.cssSelector("b"));
		    // Step 4: Get the text (product name) from the element
		    String productName = productNameElement.getText();
		    // Step 5: Compare the product name with the expected value
		    if ("ZARA COAT 3".equals(productName)) {
		        // Step 6: Store the matched product
		        prod1 = product;
		        // Step 7: Exit the loop as the product is found
		        break;
		    }
		}
		prod1.findElement(By.cssSelector(".card-body button:last-of-type")).click();


		// 2. Option 2: index based for loop
		WebElement prod1 = null;
		for(int i=0; i<products.size();i++) {
			WebElement productNameElement = products.get(i).findElement(By.cssSelector("b"));
			String productName = productNameElement.getText();
			if(productName.equals("ZARA COAT 3")) {
				prod1 = products.get(i);
				break;
			}	
		}
		prod1.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		 */
	
	}

}


