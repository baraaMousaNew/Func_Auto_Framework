package driver.traffic;

import java.util.ArrayList;

public interface CaptureTraffic <T>{

    T capture(T driver, ArrayList<String> apis);
}
