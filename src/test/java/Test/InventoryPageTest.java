package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.InventoryPage;
import Pages.LoginPage;

public class InventoryPageTest extends BaseTest{


    @Test(priority = 1)
    public void verifyFilterByNameDescending(){
        LoginPage loginPageObj = new LoginPage(driver);
        loginPageObj.loginToSystem("standard_user", "secret_sauce");

        InventoryPage inventoryPageObj = new InventoryPage(driver);
        inventoryPageObj.sortByNameDesc();

        Assert.assertTrue(
                inventoryPageObj.isProductNameSortedDesc(),
                "Products are NOT sorted by Name (Z to A)"
        );
    }

    @Test(priority = 2)
    public void verifyFilterByPriceLowToHigh(){
        InventoryPage inventoryPageObj = new InventoryPage(driver);
        inventoryPageObj.sortByPriceLowToHigh();

        Assert.assertTrue(
                inventoryPageObj.isProductPriceSortedLowToHigh(),
                "Products are NOT sorted by Price (Low to High)"
        );
    }


    @Test(priority = 3)
    public void verifyAddItemsAndNavigateToCart(){
        InventoryPage inventoryPageObj = new InventoryPage(driver);

        inventoryPageObj.addItemsToCart();
        inventoryPageObj.goToCart();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("cart"),
                "User was NOT navigated to cart page"
        );
    }
}




