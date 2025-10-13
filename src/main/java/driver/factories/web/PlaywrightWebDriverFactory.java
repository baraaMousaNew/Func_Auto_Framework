package driver.factories.web;

import driver.products.web.chrome_product.PlaywrightChrome;
import driver.products.web.firefox_product.PlaywrightFireFox;

public class PlaywrightWebDriverFactory implements WebDriverFactory{

    @Override
    public PlaywrightChrome createChrome() {
        return new PlaywrightChrome();
    }

    @Override
    public PlaywrightFireFox createFirefox() {
        return new PlaywrightFireFox();
    }

}
