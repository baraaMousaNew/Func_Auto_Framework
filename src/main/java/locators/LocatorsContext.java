package locators;

import locators.classes.*;

public class LocatorsContext {

    private Locators locators = null;

    public LocatorsContext() {
    }

    /* yet to add missing types */
    public Locators getLocatorType(String locator){
        if(locator.startsWith(LocatorsEnum.ID.label)){
            locators = new ID(locator);
        } else if (locator.startsWith(LocatorsEnum.LINK_TEXT.label)) {
            locators = new LinkText(locator);
        } else if (locator.startsWith(LocatorsEnum.PARTIAL_LINK_TEXT.label)) {
            locators = new PartialLinkText(locator);
        } else if (locator.startsWith(LocatorsEnum.XPATH.label)) {
            locators = new Xpath(locator);
        } else if (locator.startsWith(LocatorsEnum.CSS.label)) {
            locators = new CSS(locator);
        } else if (locator.startsWith(LocatorsEnum.NAME.label)) {
            locators = new Name(locator);
        } else {
            throw new UnsupportedOperationException("Unsupported locator type: " + locator);
        }
        return locators;
    }
}
