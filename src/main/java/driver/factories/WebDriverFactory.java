package driver.factories;

import driver.products.chrome_product.Chrome;
import driver.products.firefox_product.Firefox;

public interface WebDriverFactory {

    Chrome createChrome();

    Firefox createFirefox();


}
