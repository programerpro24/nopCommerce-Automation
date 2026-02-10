package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginPage {
    private WebDriver driver;
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    
    //Select Elements 
    @FindBy(id="Email")
    WebElement usernameTextbox;

    @FindBy(id="Password")
    WebElement passwordTextbox;

    @FindBy(xpath="//*[@id='main']/div/section/div/div[2]/div[1]/div/form/div[3]/button")
    WebElement loginButton;
    
    
    
    
    //Constructor     
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    
    //Dispatch Actions 
    public void enterUsername(String username) {

    	log.info("Entering username");
        usernameTextbox.clear();
        usernameTextbox.sendKeys(username);
    }

    public void enterPassword(String password) {
    	log.info("Entering password");
        passwordTextbox.clear();
        passwordTextbox.sendKeys(password);
    }

    public void clickLogin() {
    	log.info("Clicking login button...");
        loginButton.click();
    }
    
    
//    private By usernameTextBox = By.id("Email");
//    private By passwordTextBox = By.id("Password");
//    private By loginButton = By.xpath("//*[@id='main']/div/section/div/div[2]/div[1]/div/form/div[3]/button");

//    public LoginPage(WebDriver driver) {
//        this.driver = driver;
//    }
    
    
//    public void enterUsername(String username) {
//        log.info("Entering username");
//        driver.findElement(usernameTextBox).clear();
//        driver.findElement(usernameTextBox).sendKeys(username);
//    }
//
//    public void enterPassword(String password) {
//        log.info("Entering password");
//        driver.findElement(passwordTextBox).clear();
//        driver.findElement(passwordTextBox).sendKeys(password);
//    }
//
//    public void clickLogin() {
//        log.info("Clicking login button...");
//        driver.findElement(loginButton).click();
//    }
    
    
}
