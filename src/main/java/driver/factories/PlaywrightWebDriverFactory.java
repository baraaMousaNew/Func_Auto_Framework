package driver.factories;

import com.microsoft.playwright.Playwright;
import driver.products.chrome_product.PlaywrightChrome;
import driver.products.firefox_product.PlaywrightFireFox;

import java.util.Objects;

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
