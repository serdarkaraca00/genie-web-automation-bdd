package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplorePage extends BasePage {

    private final WebDriverWait wait;

    private final By heading = By.cssSelector("h1.typo-title-1");
    private final String expectedHeading = "Explore Assistants";
    private final String expectedIntro =
            "Discover smart assistants designed to simplify every part of your life.";

    private final By grokCard = By.id("assistant-card-link-grok");


    private final String grokUrlPart = "/ai-chat/grok";
    private final By grokDetailHeading = By.cssSelector("h1.typo-title-1");

    public ExplorePage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isAt() {
        boolean urlOk = driver.getCurrentUrl().contains("/ai-chat");
        try {
            String actual = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(heading)).getText().trim();
            return urlOk && expectedHeading.equals(actual);
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean introTextPresent() {
        try {
            // heading görünür olana kadar bekle (sayfa yüklensin), sonra source kontrolü
            wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
            return driver.getPageSource().contains(expectedIntro);
        } catch (TimeoutException e) {
            return false;
        }
    }


    public boolean grokCardVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(grokCard));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openGrok() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(grokCard));
        el.click();
        wait.until(ExpectedConditions.urlContains(grokUrlPart));
    }

    public boolean isGrokPageLoaded() {
        boolean urlOk = driver.getCurrentUrl().contains(grokUrlPart);
        if (urlOk) return true;
        try {
            String title = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(grokDetailHeading)).getText();
            return title != null && title.toLowerCase().contains("grok");
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean exploreElementControl() {
        if (!introTextPresent()) {
            throw new AssertionError("FAIL → Explore intro metni bulunamadı:\n" + expectedIntro);
        }
        if (!grokCardVisible()) {
            throw new AssertionError("FAIL → 'Grok' kartı görünür değil (id=assistant-card-link-grok).");
        }
        return true;
    }
}
