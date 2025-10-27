package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.ExplorePage;
import pages.HomePage;

public class GenieSteps {

    private HomePage home() { return new HomePage(Hooks.driver); }
    private ExplorePage explore() { return new ExplorePage(Hooks.driver); }

    @Given("I open the Genie web page")
    public void i_open_the_genie_web_page() { home().open(); }

    @Then("the homepage should be loaded")
    public void the_homepage_should_be_loaded() {
        Assertions.assertTrue(home().isLoaded(), "Homepage did not load as expected!");
    }

    @Then("Home page element control")
    public void element_control() {
        Assertions.assertTrue(home().elementControl(),
                "Element control failed");
    }


    @When("I go to Explore")
    public void i_go_to_explore() {
        home().goToExplore();
    }

    @Then("I should be on the Explore page")
    public void i_should_be_on_the_explore_page() {
        Assertions.assertTrue(explore().isAt(),
                "Explore page not loaded (URL or heading mismatch).");
    }

    @Then("explore element control")
    public void explore_element_control() {
        Assertions.assertTrue(explore().exploreElementControl(),
                "Explore element control failed.");
    }

    @When("I open the Grok assistant")
    public void i_open_the_grok_assistant() {
        explore().openGrok();
    }

    @Then("the Grok assistant page should be loaded")
    public void the_grok_assistant_page_should_be_loaded() {
        Assertions.assertTrue(explore().isGrokPageLoaded(),
                "Grok page not loaded (URL or heading).");
    }


}
