package basepacket;


import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class Houseofbase {

   
    public ChromeDriver driver;
    @BeforeTest

    
    public void setup() {
       
        driver = new ChromeDriver();  
        driver.manage().window().maximize();  
        driver.get("https://www.houseofem5.com/"); 
        driver.manage().window().maximize();
    }

 
    
}
