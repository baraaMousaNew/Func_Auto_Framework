package assertions;

public interface Assertions<T> {

    void assertElementIsPresent(T element);

    void assertElementNotPresent(T element);

    void assertElementVisible(T element);

    void assertElementInvisible(T element);

    void assertElementIsChecked(T element);

    void assertElementIsUnchecked(T element);

    void assertElementIsEditable(T element);

    void assertElementIsNotEditable(T element);

    void assertSelectedTextEqual(T element, String value);

    void assertSelectedTextNotEqual(T element, String value);

    void assertElementTextEqual(T element, String text);

    void assertElementTextNotEqual(T element, String text);

    void assertElementValueEqual(T element, String value);

    void assertElementValueNotEqual(T element, String value);
}
