package driver.factories;

import driver.products.chrome_product.PlaywrightChrome;
import driver.products.firefox_product.PlaywrightFireFox;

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
