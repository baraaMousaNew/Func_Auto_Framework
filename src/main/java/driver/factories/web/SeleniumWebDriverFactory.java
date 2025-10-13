package driver.factories.web;

import driver.products.web.chrome_product.SeleniumChrome;
import driver.products.web.firefox_product.SeleniumFireFox;

public class SeleniumWebDriverFactory implements WebDriverFactory{

    @Override
    public SeleniumChrome createChrome() {
        return new SeleniumChrome();
    }

    @Override
    public SeleniumFireFox createFirefox() {
        return new SeleniumFireFox();
    }
}
