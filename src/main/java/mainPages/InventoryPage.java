package mainPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private WebDriver driver;
    private By NameButton = By.xpath("//select[@class='product_sort_container']");
    private By DescendingNameOption = By.xpath("//option[@value='za']");
    private By AscendingPriceOption = By.xpath("//option[@value='lohi']");
    //private By AddToCartButton = By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']");
    private By AddSauceLabsBackpack = By.xpath("//button[@data-test='add-to-cart-sauce-labs-backpack']");
    private By AddSauceLabsFleeceJacket = By.xpath("//button[@data-test='add-to-cart-sauce-labs-fleece-jacket']");
    private By CartIcon = By.xpath("//a[@class='shopping_cart_link']");

    //constructor for driver
    public InventoryPage(WebDriver driver) {

        this.driver = driver;
    }
    public void clickOnNameButton(){

        driver.findElement(NameButton);
    }
    public void clickOnDescendingNameOption(){
        driver.findElement(DescendingNameOption).click();
    }
    public void clickOnAscendingPriceOption(){

        driver.findElement(AscendingPriceOption).click();
    }
//    public void clickOnAddToCartButton(){
//        driver.findElement(AddToCartButton).click();
//    }
    public void clickOnSauceLabsBackPackAddToCartButton(){

        driver.findElement(AddSauceLabsBackpack).click();
    }
    public void clickOnSauceLabsFleeceJacketAddToCartButton(){

        driver.findElement(AddSauceLabsFleeceJacket).click();
    }
    public void clickOnCartIcon(){

        driver.findElement(CartIcon).click();
    }
}
