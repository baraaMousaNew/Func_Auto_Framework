package driver.products.web.firefox_product;

import driver.browser_options.BrowserOptions;
import driver.products.web.WebProducts;

public interface Firefox<LocalDriver,LocalDriverOptions,RemoteDriver,RemoteDriverOptions, Z, Capabilities> extends WebProducts<LocalDriver,LocalDriverOptions,RemoteDriver,RemoteDriverOptions, Z, Capabilities> {

    @Override
    LocalDriver createLocalInstance(BrowserOptions<LocalDriverOptions, Z> browserOptions);

    @Override
    RemoteDriver createDockerInstance(BrowserOptions<RemoteDriverOptions, Z> browserOptions);

    @Override
    RemoteDriver createLambdaInstance(BrowserOptions<Capabilities, Capabilities> browserOptions);
}
