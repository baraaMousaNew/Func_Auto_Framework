package locators.classes;

import locators.Locators;
import org.openqa.selenium.By;

public class CSS implements Locators {

    private final String locator;

    public CSS(String locator) {
        this.locator = locator;
    }

    @Override
    public By seleniumFormat() {
        return By.cssSelector(this.locator.split("css=")[1].strip());
    }

    @Override
    public String playwrightFormat() {
//        return this.locator.split("css=")[1].strip();
        return this.locator;
    }
}
