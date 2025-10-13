package synchronization;

public interface ElementWait<T, Y> {

    Y waitForElementPresent(T element);

    void waitForElementIsNotPresent (T element);

    boolean waitForFieldBeEmpty(Y element);

    Y waitForElementVisible(T element);

    Y waitForElementClickable(T element);

    Y waitForElementClickableAlt(Y element);

    Y waitForElementVisibleAlt(Y element);

    boolean waitForElementInvisible(T element);

    boolean waitForElementInvisibleAlt(Y element);

    boolean waitForAttributeValueAlt(Y element, String attributeName, String attributeValue);

    boolean waitForAttributeValue(T element, String attributeName, String attributeValue);

    boolean waitForAttributeValueContainAlt(Y element, String attributeName, String attributeValue);

    boolean waitForAttributeValueContain(T element, String attributeName, String attributeValue);

    Y waitForElementDisabled(T element);

}
