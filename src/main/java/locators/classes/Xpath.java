package locators.classes;

import locators.Locators;
import org.openqa.selenium.By;

public class Xpath implements Locators {

    private final String locator;

    public Xpath(String locator) {
        this.locator = locator;
    }

    @Override
    public By seleniumFormat() {
        return By.xpath(this.locator.split("xpath=")[1].strip());
    }

    @Override
    public String playwrightFormat() {
//        return this.locator.split("xpath=")[1];
        return this.locator;
    }
}
