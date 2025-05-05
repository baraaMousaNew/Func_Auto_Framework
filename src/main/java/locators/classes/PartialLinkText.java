package locators.classes;

import locators.Locators;
import org.openqa.selenium.By;

public class PartialLinkText implements Locators {

    private final String locator;

    public PartialLinkText(String locator) {
        this.locator = locator;
    }

    @Override
    public By seleniumFormat() {
        return By.partialLinkText(this.locator.split("partialLinkText=")[1]);
    }

    @Override
    public String playwrightFormat() {
//        return "//*[contains(text(),'" + this.locator.split("partialLinkText=")[1] + "')]";
        return "xpath=//*[contains(text(),'" + this.locator.split("partialLinkText=")[1] + "')]";
    }
}
