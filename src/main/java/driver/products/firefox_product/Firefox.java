package driver.products.firefox_product;

import driver.browser_options.BrowserOptions;
import driver.products.WebProducts;

public interface Firefox<T, U> extends WebProducts<T, U> {

    @Override
    T createInstance(BrowserOptions<U> browserOptions);
}
