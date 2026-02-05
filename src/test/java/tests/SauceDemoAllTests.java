package tests;

import basePage.BaseClass;
import mainPages.CartPage;
import mainPages.InventoryPage;
import mainPages.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemoAllTests extends BaseClass {
    //testcase sidhai run garxa
    @Test(priority = 1)
    public void invalidLogin(){
        //loginpage vanney class ko object banako
        LoginPage lpg = new LoginPage(driver);
        lpg.enterUsername("locked_out_user");
        lpg.enterPassword("secret_sauce");
        lpg.clickOnLoginButton();
        String actualmessage = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
        Assert.assertEquals(actualmessage,"Epic sadface: Sorry, this user has been locked out.");

    }
    @Test(priority = 2)
    public void validLogin(){
        //loginpage vanney class ko object banako
        LoginPage lpg = new LoginPage(driver);
        lpg.enterUsername("standard_user");
        lpg.enterPassword("secret_sauce");
        lpg.clickOnLoginButton();

        // actual ra expected match garako
        String actualdata = driver.getCurrentUrl();
        Assert.assertEquals(actualdata,"https://www.saucedemo.com/inventory.html");
    }

    //inventory tests
    @Test(priority = 3)
    public void InventoryPage() {
        LoginPage lpg = new LoginPage(driver);
        lpg.enterUsername("standard_user");
        lpg.enterPassword("secret_sauce");
        lpg.clickOnLoginButton();
        InventoryPage ipg = new InventoryPage(driver);
        ipg.clickOnDescendingNameOption();
        ipg.clickOnAscendingPriceOption();
        //ipg.clickOnAddToCartButton();
    }
        @Test(priority = 4)
        public void AddItems() {
            LoginPage lpg = new LoginPage(driver);
            lpg.enterUsername("standard_user");
            lpg.enterPassword("secret_sauce");
            lpg.clickOnLoginButton();
            InventoryPage ipg = new InventoryPage(driver);
            ipg.clickOnSauceLabsBackPackAddToCartButton();
            ipg.clickOnSauceLabsFleeceJacketAddToCartButton();
            ipg.clickOnCartIcon();
        }



    @Test(priority = 5)
    public void CartPage(){
        LoginPage lpg = new LoginPage(driver);
        lpg.enterUsername("standard_user");
        lpg.enterPassword("secret_sauce");
        lpg.clickOnLoginButton();
        InventoryPage ipg = new InventoryPage(driver);
        ipg.clickOnSauceLabsBackPackAddToCartButton();
        ipg.clickOnSauceLabsFleeceJacketAddToCartButton();
        ipg.clickOnCartIcon();
        CartPage cpg = new CartPage(driver);
        cpg.ClickOnCheckOutButton();
        cpg.ClickOnFirstNameField();
        cpg.ClickOnLastNameField();
        cpg.ClickOnZipCodeField();
        cpg.ClickOnContinueButton();
        cpg.ClickOnFinishButton();
        String actualMessage = cpg.getSuccessMessage();
        Assert.assertEquals(actualMessage, "Thank you for your order!");
    }

}
