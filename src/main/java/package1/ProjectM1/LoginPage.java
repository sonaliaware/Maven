package package1.ProjectM1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage
{

  public WebDriver driver;
  @FindBy(name="email")
  private WebElement email;
	
  @FindBy(xpath="//input[@class='a-button-input']")
  private WebElement continueButton;
  
   @FindBy(name="password")
   private WebElement password;
	
   @FindBy(id="signInSubmit")
   private WebElement SubmitButton;
   
   public void enteruser() throws InterruptedException
   {
	   email.sendKeys("8177945752");
	   Thread.sleep(1000);
   }
   public void Clickcontinue() throws InterruptedException
   {
	   continueButton.click();
	   Thread.sleep(1000);
   }
   public void Enterpass() throws InterruptedException
   {
	   password.sendKeys("Automation@2025");
	   Thread.sleep(1000);
   }
   public void ClickSubmit() throws InterruptedException
   {
	   SubmitButton.click();
	   Thread.sleep(2000);
   }
   public LoginPage (WebDriver driver)
	  {
		  PageFactory.initElements(driver, this);
	  }
}
