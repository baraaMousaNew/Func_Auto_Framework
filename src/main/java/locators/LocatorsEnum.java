package locators;

import driver.enums.AutomationToolsEnum;

public enum LocatorsEnum {

    ID("id"),

    XPATH("xpath"),

    CSS("css"),

    LINK_TEXT("linkText"),

    PARTIAL_LINK_TEXT("partialLinkText"),

    NAME("name");

    public final String label;

    private LocatorsEnum(String label) {
        this.label = label;
    }

    public static LocatorsEnum valueOfLabel(String label) {
        for (LocatorsEnum e : values()) {
            if (e.label.equals(label)) {
                return e;
            }
        }
        throw new UnsupportedOperationException("Label " + label + " doesn't match any enum");
    }
}
