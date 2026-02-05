package mainPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;  //object
    private By usernameField = By.xpath("//input[@placeholder='Username']");
    private By passwordField = By.xpath("//input[@placeholder='Password']");
    private By loginButton = By.id("login-button");



    //constructor for driver
    public LoginPage(WebDriver driver){
        this.driver=driver;
    }
    public void enterUsername(String username){
        driver.findElement(usernameField).sendKeys(username);

    }
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }
    public void clickOnLoginButton() {
        driver.findElement(loginButton).click();
    }


}
