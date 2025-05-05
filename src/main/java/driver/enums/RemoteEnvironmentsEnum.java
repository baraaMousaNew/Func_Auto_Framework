package driver.enums;

public enum RemoteEnvironmentsEnum {

    LAMBDA("lambda"),

    DOCKER("docker");

    public final String label;

    private RemoteEnvironmentsEnum(String label) {
        this.label = label;
    }

    public static RemoteEnvironmentsEnum valueOfLabel(String label) {
        for (RemoteEnvironmentsEnum e : values()) {
            if (e.label.equals(label)) {
                return e;
            }
        }
        throw new UnsupportedOperationException("Label " + label + " doesn't match any enum");
    }
}
