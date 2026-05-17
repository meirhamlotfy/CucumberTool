package MyPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class home_page {
    WebDriverWait wait;
    WebDriver Browser;
    public final By Categories=By.cssSelector("div.list-group>a[id='itemc']");
    public final By SignUp=By.id("signin2");
    public final By Login = By.id("login2");
    public final By Cart=By.id("cartur");
    public final By RightCursor=By.className("carousel-control-next-icon");
    public final By AllPhonesLocators =By.cssSelector("[class=\"col-lg-4 col-md-6 mb-4\"]");

    public home_page (WebDriver Browser){
        this.Browser=Browser;
        wait=new WebDriverWait(Browser, Duration.ofSeconds(2));

    }
    public void Click_On_Category(int index)
    {
        List<WebElement> All_Categories = Browser.findElements(Categories);
        All_Categories.get(index).click();
    }
    public void ClickOnRightCursor()
    {
        Browser.findElement(RightCursor).click();
    }
    public void ClickOnLoginButton()
    {
        Browser.findElement(Login).click();
    }

    public void ClickOnCartButton()
    {
        Browser.findElement(Cart).click();
    }
    public void ClickOnSignUpButton()
    {
        Browser.findElement(SignUp).click();
    }
    public int GetNumberOfPhones(){
        return wait.until(ExpectedConditions.visibilityOfAllElements(Browser .findElements(AllPhonesLocators))).size();
    }
}


