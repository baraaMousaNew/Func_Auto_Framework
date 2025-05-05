package driver.enums;

import auxiliary.Colors;

public enum WebBrowsersEnum {

    CHROME("chrome"),

    FIREFOX("firefox"),

    EDGE("edge");

    public final String label;

    private WebBrowsersEnum(String label) {
        this.label = label;
    }

    public static WebBrowsersEnum valueOfLabel(String label) {
        for (WebBrowsersEnum e : values()) {
            if (e.label.equals(label)) {
                return e;
            }
        }
        throw new UnsupportedOperationException("Label " + label + " doesn't match any enum");
    }
}
