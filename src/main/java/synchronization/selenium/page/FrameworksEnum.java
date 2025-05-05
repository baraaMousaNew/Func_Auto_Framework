package synchronization.selenium.page;

import driver.enums.WebBrowsersEnum;

public enum FrameworksEnum {

    ANGULAR("angular"),

    NEXT_JS("nextjs"),

    REACT("react");

    public final String label;

    private FrameworksEnum(String label) {
        this.label = label;
    }

    public static FrameworksEnum valueOfLabel(String label) {
        for (FrameworksEnum e : values()) {
            if (e.label.equals(label)) {
                return e;
            }
        }
        throw new UnsupportedOperationException("Label " + label + " doesn't match any enum");
    }

}
