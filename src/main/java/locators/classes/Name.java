package locators.classes;

import locators.Locators;
import org.openqa.selenium.By;

public class Name implements Locators {

    private final String locator;

    public Name(String locator) {
        this.locator = locator;
    }

    @Override
    public By seleniumFormat() {
        return By.name(this.locator.split("name=")[1]);
    }

    @Override
    public String playwrightFormat() {
//        return "//*[@name='" + this.locator.split("name=")[1] +"']";
        return "xpath=//*[@name='" + this.locator.split("name=")[1] +"']";
    }
}
