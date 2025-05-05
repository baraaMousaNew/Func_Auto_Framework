package driver.enums;

public enum AutomationToolsEnum {

    SELENIUM("selenium"),

    PLAYWRIGHT("playwright"),

    REST_ASSURED("rest-assured");

    public final String label;

    private AutomationToolsEnum(String label) {
        this.label = label;
    }

    public static AutomationToolsEnum valueOfLabel(String label) {
        for (AutomationToolsEnum e : values()) {
            if (e.label.equals(label)) {
                return e;
            }
        }
        throw new UnsupportedOperationException("Label " + label + " doesn't match any enum");
    }
}
