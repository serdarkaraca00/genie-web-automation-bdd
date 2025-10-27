package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class HomePage extends BasePage {

    private final WebDriverWait wait;

    private final By newChatButton = By.id("chat-sidebar-new-chat-button");
    private final By welcomeText = By.cssSelector("h1.typo-title-1");
    private final String expectedWelcomeText = "What can I help with?";
    private final By exploreButton = By.id("chat-sidebar-nav-item-button-Explore");


    public HomePage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://chatbotai.com/");
    }

    public boolean isLoaded() {
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        return title != null && !title.isBlank() && url.startsWith("https://chatbotai.com");
    }

    public boolean buttonControl(By locator) {
        try {
            WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
            return el.isDisplayed() && el.isEnabled();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean textControl(By locator, String expected) {
        try {
            WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            String actual = el.getText().trim();
            return expected.trim().equals(actual);
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean elementControl() {

        List<Boolean> results = new ArrayList<>();

        results.add(buttonControl(newChatButton));
        results.add(textControl(welcomeText, expectedWelcomeText));

        return results.stream().allMatch(r -> r);
    }


    public void goToExplore() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(exploreButton));
        btn.click();
        wait.until(ExpectedConditions.urlContains("/ai-chat"));
    }


}
