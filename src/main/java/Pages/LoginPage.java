package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	private WebDriver driver;
	
	//PageFactory used in POM
	@FindBy(id="Email")
	WebElement username;
	
	
	@FindBy(id="Password")
	WebElement password;
	
	@FindBy(xpath="//*[contains(text(),'Log in')]")
	WebElement button;
	
	
	//By class method
//private By username= By.id("Email");
//private By password=By.id("Password");
//private By button = By.xpath("//*[contains(text(),'Log in')]");

public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	//this.driver=driver;
}

public void UserName(String Username) {
	username.clear();
	username.sendKeys(Username);
	//driver.findElement(username).sendKeys(Username);
}

public void Password(String Password) {
	password.clear();
	password.sendKeys(Password);
	//driver.findElement(password).sendKeys(Password);
}

public void ButtonClick() {
	button.click();
	//driver.findElement(button).click();
}
}
