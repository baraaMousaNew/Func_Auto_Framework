package auxiliary;

import driver.DriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

public class StaticHelper {

    public static void seleniumHighlight(WebElement webElement, Colors color){
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript(String.format("arguments[0].setAttribute('style', 'border: 2px solid %s !important;')", color.label),
                webElement);
    }

    public static void seleniumLowlight(WebElement element){
        try{
            JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
            js.executeScript("arguments[0].removeAttribute('style')", element);
        }catch (StaleElementReferenceException e){

        }

    }


}
