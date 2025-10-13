package driver.products.web;

import driver.browser_options.BrowserOptions;

public interface WebProducts<LocalDriver,LocalDriverOptions,RemoteDriver,RemoteDriverOptions, Z, Capabilities>{

    LocalDriver createLocalInstance(BrowserOptions<LocalDriverOptions, Z> browserOptions);

    RemoteDriver createDockerInstance(BrowserOptions<RemoteDriverOptions, Z> browserOptions);

    RemoteDriver createLambdaInstance(BrowserOptions<Capabilities, Capabilities> browserOptions);
}
