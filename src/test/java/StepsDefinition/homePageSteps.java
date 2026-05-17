package StepsDefinition;

import Hooks.hooks;
import MyPages.home_page;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import static org.testng.Assert.assertEquals;

public class homePageSteps {

    home_page homepage=new home_page(hooks.Browser);
    @Given(":user navigate to home page")
    public void userNavigateToHomePage() {
         assertEquals(hooks.Browser.getCurrentUrl(),"https://www.demoblaze.com/");
    }

    @When(":user click on phone category")
    public void userClickOnPhoneCategory() {
        homepage.Click_On_Category(0);

    }

    @Then(":product should be filtered with phone only")
    public void productShouldBeFilteredWithPhoneOnly() {
        int number=homepage.GetNumberOfPhones();
        Assert.assertEquals(homepage.GetNumberOfPhones(),7);

    }
//
//    @When(":user click on laptop category")
//    public void userClickOnLaptopCategory() {
//
//
//    }
//
//    @Then(":product should be filtered with laptop only")
//    public void productShouldBeFilteredWithLaptopOnly() {
//
//
//    }
}
