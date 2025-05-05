import actions.Actions;
import actions.ActionsContext;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Example2 {

    @Test
    public void test_case_2(){
        Actions actions = new ActionsContext().getActions();
        actions.navigate("/signin");
    }
}
