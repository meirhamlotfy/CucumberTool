package StepsDefinition;

import MyPages.loginPage;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginPageSteps {
   // home_page

    @Before(order = 1)
    public void PrecondiftionBeforeSenario(){
     //   homepage.C
    }


    @Given(":user navigate to login page")
    public void userNavigateToLoginPage() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @When(":User inter valid username and password")
    public void userInterValidUsernameAndPassword() {
      //  loginPage
    }

    @Then(":user can wellcome massage in home apge")
    public void userCanWellcomeMassageInHomeApge() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @When(":User inter invalid username and password")
    public void userInterInvalidUsernameAndPassword() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then(":massage appear incoeerct username or password")
    public void massageAppearIncoeerctUsernameOrPassword() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
    public String GetAlertText(){

    }
}
