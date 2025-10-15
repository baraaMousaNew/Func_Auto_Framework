package assertions;

import java.util.List;

public interface Assertions<T> {

    void assertElementIsPresent(T element);

    void assertElementNotPresent(T element);

    void assertElementVisible(T element);

    void assertElementVisibleOfOrder(T element, int order);

    void assertElementInvisibleOfOrder(T element, int order);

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

    void assertPageUi(int height, int width);

    void assertElementUi(T element, int height, int width);

    void assertElementStyle(T element, String cssProperty, String cssValue);

    void assertElementTextContentEqual(T element, String text);

    String assertAIResponseSimilarity(String expected, String actual);

    String assertAIResponseSimilarityAR(String expected, String actual);

    String assertAIResponseHallucination(List<String> sources, String actual);
}
