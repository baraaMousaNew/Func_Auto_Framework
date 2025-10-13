package screenshots;

import java.nio.file.Path;

public interface Screenshots<T> {

    boolean comparePage(Path screenshotPath);

    boolean setBaselinePage(Path screenshotPath);

    boolean compareElement(T element, Path screenshotPath);

    boolean setBaselineElement(T element, Path screenshotPath);

}
