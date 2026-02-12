package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class CheckOutPage {
    private WebDriver driver;


    private By firstName = By.id("first-name");

    private By lastName = By.id("last-name");


    private By zipCode = By.id("postal-code");

    private By continueBtn = By.id("continue");

    private By finishButton = By.id("finish");


    private By successMsg = By.className("complete-header");

    public CheckOutPage(WebDriver driver){
        this.driver = driver;
    }


    public void fillCheckoutInfo(){
        driver.findElement(firstName).sendKeys("Alisha");
        driver.findElement(lastName).sendKeys("Chaudhary");
        driver.findElement(zipCode).sendKeys("54600");
        driver.findElement(continueBtn).click();
    }


    public void finishCheckout(){
        driver.findElement(finishButton).click();
    }

    public String getSuccessMessage(){
        return driver.findElement(successMsg).getText();
    }
}
