package driver.products.chrome_product;

import driver.browser_options.BrowserOptions;
import driver.products.WebProducts;

public interface Chrome<T,U> extends WebProducts<T,U> {

    @Override
    T createInstance(BrowserOptions<U> browserOptions);
}
