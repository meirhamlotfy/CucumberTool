package MyPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
//define attrebutes
public class loginPage {
    WebDriver Browser;
    WebDriverWait wait;
    public final By loginButton= By.id("login2");
    public final By username=By.id("loginusername");
    public final By Password=By.id("loginpassword");
    public final By login=By.cssSelector("[onclick=\"logIn()\"]");
    public final By loginTitle=By.id("logInModalLabel");

    // conesteractor
    public loginPage (WebDriver Browser){
        this.Browser=Browser;
        wait=new WebDriverWait(Browser, Duration.ofSeconds(2));

    }

    public void clickOnLOGINbUTON(){Browser.findElement(loginButton).click();}
    public void EnterUserName(){Browser.findElement(username).sendKeys("fady123");}
    public void EnterPassword(){Browser.findElement(Password).sendKeys("123");}
    public void clickOnLogin(){Browser.findElement(login).click();}
    public boolean CheckLogintitleisDesplaged(){return Browser.findElement(loginTitle).isDisplayed();}
    public final By CloseButton = By.xpath("(//button[text()='Close'] ) [3]");


        public void Enter_Username(String EnteredUsername)
        {
            wait.until(ExpectedConditions.visibilityOfElementLocated(username));
            Browser.findElement(username).sendKeys(EnteredUsername);

        }
        public void Enter_Password(String EnteredPassword)
        {
            Browser.findElement(Password).sendKeys(EnteredPassword);
        }
        public void ClickOnLogin()
        {
            Browser.findElement(login).click();
        }
        public void ClickOnCloseButton()
        {
            Browser.findElement(CloseButton).click();
        }







}
