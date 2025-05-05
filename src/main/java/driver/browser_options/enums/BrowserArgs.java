package driver.browser_options.enums;

import auxiliary.Colors;

public enum BrowserArgs {

    HEADLESS("--headless"),
    INCOGNITO("--incognito"),
    MAXIMIZED("--start-maximized"),
    HEADED("--headed");

    public final String label;

    BrowserArgs(String label){
        this.label = label;
    }

    public static BrowserArgs valueOfLabel(String label) {
        for (BrowserArgs e : values()) {
            if (e.label.equals(label)) {
                return e;
            }
        }
        throw new UnsupportedOperationException("Label " + label + " doesn't match any enum");
    }

}
