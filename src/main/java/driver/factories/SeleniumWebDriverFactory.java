package driver.factories;

import driver.products.chrome_product.SeleniumChrome;
import driver.products.firefox_product.SeleniumFireFox;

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
