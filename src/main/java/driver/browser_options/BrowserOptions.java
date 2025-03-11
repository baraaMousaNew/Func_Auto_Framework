package driver.browser_options;

import java.util.List;

public interface BrowserOptions <T>{

    T getBrowserOptions();

    List<String> arguments(List<String> list);
}
