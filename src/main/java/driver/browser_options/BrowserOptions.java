package driver.browser_options;

import java.util.Collection;
import java.util.List;

public interface BrowserOptions <T,Y>{

    T getBrowserOptions();

//    List<String> arguments(List<String> list);

    Y arguments(Y arguments);
}
