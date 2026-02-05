package mainPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;
    private By CheckoutButton = By.id("checkout");
    private By FirstNameField = By.xpath("//input[@placeholder='First Name']");
    private By LastNameField = By.xpath("//input[@placeholder='Last Name']");
    private By ZipCodeField = By.xpath("//input[@placeholder='Zip/Postal Code']");
    private By ContinueButton = By.xpath("//input[@type='submit']");
    private By FinishButton = By.xpath("//button[@data-test='finish']");
    private By SuccessMessage = By.xpath("//h2[@class='complete-header']");

    public CartPage(WebDriver driver) {

        this.driver = driver;
    }
    public void ClickOnCheckOutButton(){
        driver.findElement(CheckoutButton).click();
    }
    public void ClickOnFirstNameField(){
        driver.findElement(FirstNameField).sendKeys("Shruti");
    }
    public void ClickOnLastNameField(){
        driver.findElement(LastNameField).sendKeys("Gupta");
    }
    public void ClickOnZipCodeField(){
        driver.findElement(ZipCodeField).sendKeys("041");
    }
    public void ClickOnContinueButton(){
        driver.findElement(ContinueButton).click();
    }
    public void ClickOnFinishButton(){
        driver.findElement(FinishButton).click();
    }
    public String getSuccessMessage() {
        return driver.findElement(SuccessMessage).getText();
    }

}
