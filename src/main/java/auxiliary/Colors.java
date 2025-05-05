package auxiliary;

import driver.enums.AutomationToolsEnum;

public enum Colors {

    RED("red"),

    BLUE("blue");

    public final String label;

    private Colors(String label){
        this.label = label;
    }

    public static Colors valueOfLabel(String label) {
        for (Colors e : values()) {
            if (e.label.equals(label)) {
                return e;
            }
        }
        throw new UnsupportedOperationException("Label " + label + " doesn't match any enum");
    }
}
