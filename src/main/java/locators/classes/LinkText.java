package locators.classes;

import locators.Locators;
import org.openqa.selenium.By;

public class LinkText implements Locators {

    private final String locator;

    public LinkText(String locator) {
        this.locator = locator;
    }

    @Override
    public By seleniumFormat() {
        return By.linkText(this.locator.split("linkText=")[1].strip());
    }

    @Override
    public String playwrightFormat() {
//        return "//*[text()='" + this.locator.split("linkText=")[1] + "']";
        return "xpath=//*[text()='" + this.locator.split("linkText=")[1] + "']";
    }
}
