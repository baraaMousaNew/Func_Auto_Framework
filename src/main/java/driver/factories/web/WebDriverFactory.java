package driver.factories.web;

import driver.products.web.chrome_product.Chrome;
import driver.products.web.firefox_product.Firefox;

public interface WebDriverFactory {

    Chrome createChrome();

    Firefox createFirefox();


}
