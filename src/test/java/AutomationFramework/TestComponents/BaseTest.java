package AutomationFramework.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import AutomationFramework.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	// declare global variable
	public WebDriver driver;
	public LandingPage landingPage;
	
	public WebDriver initializeDriver() throws IOException 
	{
		//-->Properties class: can read global properties
		Properties prop = new Properties();
		//send file as input stream. System.getProperty("user.dir"): system gives local path until this project
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\resources\\GlobalData.properties");
		prop.load(fis);//load properties file
		
		//choose browser to run framework from cmd. give in mvn command or take from properties file..
		//if given in mvn command: mvn test -PRegression -Dbrowser=edge:- framework will run on that browser if its null then browser value taken from Global properties file 
		String browserName = System.getProperty("browser")!=null? System.getProperty("browser"):prop.getProperty("browser");
		//String browserName = prop.getProperty("browser");
		if (browserName.contains("chrome"))
			{
			//--> To RUN chrome in headless mode: ChromeOptions class. set configurations for chrome 
			ChromeOptions options = new ChromeOptions();
			// Initialize WebDriver Manager
			WebDriverManager.chromedriver().setup();//chromeDriver will be automatically downloaded in my system based on my current browser version	
			if (browserName.contains("headless"))
			{
			options.addArguments("headless");//headless mode
			}
			// CREATE DRIVER FIRST
	        driver = new ChromeDriver(options);
	        // USE DRIVER AFTER INITIALIZATION
			driver.manage().window().setSize(new Dimension(1440,900));//set browser window size
			}
		else if(browserName.equalsIgnoreCase("firefox")) 
			{
				//firefox
			}
		else if(browserName.equalsIgnoreCase("edge")) 
			{
			System.setProperty("webdriver.edge.driver","C:\\Users\\Gauri\\Documents\\edgedriver_win64\\msedgedriver.exe");
			driver = new EdgeDriver();
			}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
        
		return driver;
	}
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException
	{
		
		driver = initializeDriver();
		landingPage = new LandingPage(driver); //activated declared variable
		landingPage.goTo();
		return landingPage;	
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown()
	{
		driver.close();
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException 
	{
		// readFileToString method reads json and converts that into string variable
		String jsonContent = FileUtils.readFileToString(
				new File(System.getProperty("user.dir")+filePath), 
				StandardCharsets.UTF_8);

		// convert string to HashMap: jackson.databind. now this data is a list with 2 arguments: {map, map}
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data =
		        mapper.readValue(jsonContent,
		                new TypeReference<List<HashMap<String, String>>>() {});
		return data;

	}
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException 
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
	}

}
