
import driver.TestTool;
import driver.enums.AutomationToolsEnum;
import org.testng.Assert;
import org.testng.annotations.Test;
import actions.Actions;
import actions.ActionsContext;
import assertions.Assertions;
import assertions.AssertionsContext;


public class DefaultSuite {

	@Test
	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
	public void tc_39 () {

		Assertions assertions = new AssertionsContext().getAssertions();
		Actions actions = new ActionsContext().getActions();
		actions.navigate("https://nbula.dev.cntxt.tools/signin?from=%2F");
	}

	@Test
	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
	public void tc_40 () {
		Assertions assertions = new AssertionsContext().getAssertions();
		Actions actions = new ActionsContext().getActions();
		actions.navigate("https://nbula.dev.cntxt.tools/signin?from=%2F");
		actions.fillText("id=:r2:", "lahos15411@barodis.com");
		actions.fillText("id=outlined-adornment-password", "A123456/bb");
		actions.click("xpath=//button[text()='Continue']");
	}



}

