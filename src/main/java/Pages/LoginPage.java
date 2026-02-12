package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;


    private By userNameField = By.id("user-name");


    private  By passwordField = By.id("password");


    private  By loginButton = By.id("login-button");


    private  By lockedOutUserErrorMessage = By.tagName("h3");



    public LoginPage(WebDriver driver){
        this.driver = driver;
    }


    public String getLockedOutUserErrorMessage(){
        return driver.findElement(lockedOutUserErrorMessage).getText();
    }

    public void loginToSystem(String userNameValue, String passwordValue){
        driver.findElement(userNameField).sendKeys(userNameValue);
        driver.findElement(passwordField).sendKeys(passwordValue);
        driver.findElement(loginButton).click();
    }

}
