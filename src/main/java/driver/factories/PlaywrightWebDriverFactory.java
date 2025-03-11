package driver.factories;

import com.microsoft.playwright.Playwright;
import driver.products.chrome_product.Chrome;
import driver.products.chrome_product.PlaywrightChrome;
import driver.products.firefox_product.Firefox;
import driver.products.firefox_product.PlaywrightFireFox;
import net.bytebuddy.implementation.bytecode.Throw;

import java.util.Objects;

public class PlaywrightWebDriverFactory implements WebDriverFactory{

    private static Playwright playwright;

    public PlaywrightWebDriverFactory() {
        if(Objects.isNull(playwright)){
            try{
                playwright = Playwright.create();
            }catch (Exception e){
                throw new RuntimeException("Error initializing playwright: " + e);
            }
        }
    }

    @Override
    public PlaywrightChrome createChrome() {
        return new PlaywrightChrome(playwright);
    }

    @Override
    public PlaywrightFireFox createFirefox() {
        return new PlaywrightFireFox(playwright);
    }
}
