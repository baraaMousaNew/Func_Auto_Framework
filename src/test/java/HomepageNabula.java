
import org.testng.annotations.Test;
import actions.Actions;
import actions.ActionsContext;
import assertions.Assertions;
import assertions.AssertionsContext;


public class HomepageNabula {

	@Test
	public void test_case_1 () {

		Assertions assertions = new AssertionsContext().getAssertions();
		Actions actions = new ActionsContext().getActions();
		actions.navigate("locator_1");
		actions.fillText("locator_2", "test@test.com");
		actions.fillText("locator_3", "3232323232323");
		actions.click("locator_4");
		assertions.assertElementIsPresent("locator_5");
		assertions.assertElementTextEqual("locator_6", "User not found.");


	}

//	@Test
//	public void test_case_2 () {
//
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		actions.navigate("locator_1");
//		assertions.assertElementTextEqual("locator_7", "Sign in with Google");
//		assertions.assertElementIsPresent("locator_8");
//
//
//	}



}

