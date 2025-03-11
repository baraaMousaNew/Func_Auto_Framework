package driver.products;

import driver.browser_options.BrowserOptions;

public interface WebProducts <T,U>{

    T createInstance(BrowserOptions<U> browserOptions);
}
