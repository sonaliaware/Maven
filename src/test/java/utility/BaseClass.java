package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass
{  
	public WebDriver driver;
	@Parameters("browser")
    @BeforeMethod
    public void launch(String namofBrowser) throws InterruptedException
    {
    	if(namofBrowser.equals("chrome"))
    	{
    		driver=new ChromeDriver();
    	}
    	if(namofBrowser.equals("edge"))
    	{
    		driver=new EdgeDriver();
    	}
    	
    	driver.get("https://www.amazon.in");
    	driver.navigate().refresh();
    	driver.manage().window().maximize();
    	
    }
    @AfterMethod
    public void Quit()
    {
    	driver.quit();
    }
	
	
	
	
	
	
	
}
