package actions;

public interface Actions <T>{

    void navigate(String url);

    void click(T element);

    void fillText(T element, String value);

    void doubleClick(T element);

    void check(T element);

    void uncheck(T element);

    void hover(T element);

    void clear(T element);

    void selectByValue(T element, String value);

    void selectByIndex(T element, int index);

    void switchToCurrentTab(int tabOrder);

    void dragAndDrop(T locatorFrom, T locatorTo);

}
