package Test;
import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.*;

public class CheckOutPagetest extends BaseTest{


    @Test
    public void completeCheckoutTest(){
        LoginPage loginPageObj = new LoginPage(driver);
        loginPageObj.loginToSystem("standard_user", "secret_sauce");

        InventoryPage ip = new InventoryPage(driver);
        ip.addItemsToCart();
        ip.goToCart();

        CartPage cp = new CartPage(driver);
        cp.clickCheckout();

        CheckOutPage checkOutPageObj = new CheckOutPage(driver);
        checkOutPageObj.fillCheckoutInfo();
        checkOutPageObj.finishCheckout();

        Assert.assertEquals(
                checkOutPageObj.getSuccessMessage(),
                "Thank you for your order!"
        );
    }
}