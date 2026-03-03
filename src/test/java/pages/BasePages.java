package pages;

import org.openqa.selenium.WebDriver;

public abstract class BasePages {

    protected final WebDriver driver;

    protected BasePages(WebDriver driver) {
        this.driver = driver;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}

