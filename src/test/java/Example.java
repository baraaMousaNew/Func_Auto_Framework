import actions.Actions;
import actions.ActionsContext;
import assertions.Assertions;
import assertions.AssertionsContext;
import org.testng.annotations.Test;

public class Example {

    @Test
    public void test_case_1() {
       Actions actions = new ActionsContext().getActions();
       actions.navigate("/signin");
       actions.fillText("css=.MuiOutlinedInput-input", "myEmail@gmail.com");
       actions.click("css=.MuiButtonBase-root");
       Assertions assertions = new AssertionsContext().getAssertions();
       assertions.assertElementInvisible("xpath=//div[@class='me']");
    }



}
