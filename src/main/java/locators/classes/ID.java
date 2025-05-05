package locators.classes;

import locators.Locators;
import org.openqa.selenium.By;

public class ID implements Locators {

    private final String locator;

    public ID(String locator) {
        this.locator = locator;
    }

    @Override
    public By seleniumFormat() {
        return By.id(this.locator.split("id=")[1].strip());
    }

    @Override
    public String playwrightFormat() {
//        return "#" + this.locator.split("id=")[1];
        return this.locator;
    }
}
