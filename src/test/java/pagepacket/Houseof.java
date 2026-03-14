package pagepacket;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class Houseof {
	ChromeDriver driver;
	 @FindBy(xpath = "//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
	 WebElement login;
	 
	 @FindBy(id = "CustomerEmail")
	 WebElement email;
	 
	 @FindBy(id = "CustomerPassword")
	 WebElement password;
	 
	 @FindBy(xpath = "//*[@id=\"customer_login\"]/div/div[3]/input")
	 WebElement signin;
	 
	 @FindBy(xpath = "//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]/span")
	 WebElement collections;
	 
	 @FindBy(xpath = "//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[1]/div/div/div/a")
	 WebElement subitem;
	 
	 @FindBy(xpath = "//*[@id=\"shopify-section-template--18112277381174__full_screen_banner_zhLmPB\"]/section/div/div/a")
	 WebElement shopeall;
	 
	 @FindBy(className = "boost-sd__sorting-value")
	 WebElement sortby;
	 
	 @FindBy(xpath = "//*[@id=\"8237572587574\"]/div[1]/div[2]/div/div/a")
	 WebElement image;
	
	 @FindBy(xpath = "//*[@id=\"8237572587574\"]/div[1]/div[2]/div/div/div[2]/button")
	 WebElement addtocart;
	 
	 @FindBy(xpath = "//*[@id=\"8207568601142\"]/div[1]/div[2]/div/div/a")
	 WebElement image2;
	 
	 @FindBy(xpath = "//*[@id=\"8207568601142\"]/div[1]/div[2]/div/div/div[2]/button")
	 WebElement addtocart2;
	

	
	 public Houseof(ChromeDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
	
	
	
	
	//---------------TITLE VERIFICATION--------------------------------------
	
	 public void titleverification() {
		    String expectedTitle = "Best Body Perfume Brand for Men and Women Online in India – House of EM5";
		    String actualTitle = driver.getTitle();
		    System.out.println(actualTitle);
		    Assert.assertEquals(actualTitle, expectedTitle);
		}
		
	//click the login-------------------------------------------------
	public void logclick() {
		login.click();
		driver.navigate().back();
		
		
	}
	
	 public void verifyLogin() {
		 String actualUrl = driver.getCurrentUrl();

		    if(actualUrl.contains("/account")) {
		        System.out.println("Login Successful");
		    } else {
		        System.out.println("Login Failed");
		    }

		    Assert.assertTrue(actualUrl.contains("/account"), "Login not successful");
		}
	  //form submission  
	public void formsub() {
		login.click();
		email.sendKeys("Demouserbot07@gmail.com");
		password.sendKeys("123123");
		signin.click();
		driver.navigate().back();
		
		
		
	}
	//hover over the item
	public void hoverover() {
		Actions act=new Actions(driver);
		act.moveToElement(collections).perform();
		subitem.click();
		driver.navigate().back();
		driver.navigate().back();
		
		
	}
	/*public void dropdown() {
		WebElement sort = driver.findElement(By.id("sortby"));
		Select sc = new Select(sort);
		sc.selectByVisibleText("Price descending");*/
		
		
				
	//}
	public void hoverover2() {
		shopeall.click();
		Actions act=new Actions(driver);
		act.moveToElement(image).perform();
		addtocart.click();
		driver.navigate().back();
		
		
	}
	//add product to cart and take screenshot
	public void producttocart() throws IOException {
		shopeall.click();
		Actions act=new Actions(driver);
		act.moveToElement(image2).perform();
		addtocart2.click();
		 
		 TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);

	        // Save in project folder
	        File dest = new File("./screenshots/cart.png");
	        FileUtils.copyFile(src, dest);
	        
		
		
		
	}
	
	public void end() {
		driver.quit();
	}

}
