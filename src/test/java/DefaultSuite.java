
import org.testng.annotations.Test;
import actions.Actions;
import actions.ActionsContext;
import assertions.Assertions;
import assertions.AssertionsContext;
import page_locators.chat.ChatPO;
import page_locators.login.LoginPO;
import providers.AIProviders;
import synchronization.ElementWait;
import synchronization.ElementWaitContext;
import synchronization.PageWait;
import synchronization.PageWaitContext;

import java.util.List;


public class DefaultSuite {

//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	public void ChatWidgetLoadsCorrectlyOnWeb (String username, String password) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.assertChatUI(-1, -1);
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	public void ChatWidgetLoadsCorrectlyOnMobile(String username, String password) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.assertChatUI(375,667);
//	}
//
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	public void CanSendMessageOnChat(String username, String password) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.fillNewChat("test value");
//		chatPage.assertChatText("test value");
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	public void chatIsPresentedCorrectlyInChat(String username, String password) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.fillAndSendNewChat("what should I call you?");
//		chatPage.changeChatResponseText("I am doing all good  how r u what do you want me to do for you");
//		chatPage.assertChatResponseUI(-1, -1);
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	public void arabicShowsCorrectlyInChat(String username, String password) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.fillAndSendNewChat("ماذا اناديك؟");
//		chatPage.assertChatResponseStyle();
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	public void inputClearedAfterSending(String username, String password) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.fillAndSendNewChat("what should I call you?");
//		chatPage.assertChatFieldIsEmpty();
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	public void scrollIsAppliedForChat(String username, String password) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.fillAndSendNewChat("what should I call you?");
//		chatPage.fillAndSendNewChat("where are you from?");
//		chatPage.fillAndSendNewChat("What model do you use?");
//		chatPage.assertMessageIsVisible(2);
//		chatPage.assertMessageIsInvisible(0);
//	}
//
	@Test(dataProvider = "similarity-prompt-provider", dataProviderClass = AIProviders.class)
	public void aiResponsesAreClear(String username, String password, String prompt, String expectedResponse) {
		Assertions assertions = new AssertionsContext().getAssertions();
		Actions actions = new ActionsContext().getActions();
		ElementWait elementWait = new ElementWaitContext().getElementWait();
		PageWait pageWait = new PageWaitContext().getPageWait();
		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
		loginPage.navigate();
		loginPage.login(username, password);
		chatPage.fillAndSendNewChat(prompt);
		chatPage.assertResponseIsSimilar(expectedResponse);
	}

//	@Test(dataProvider = "similarity-prompt-provider", dataProviderClass = AIProviders.class)
//	public void aiResponsesAreClearArabic(String username, String password, String prompt, String expectedResponse) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.fillAndSendNewChat(prompt);
//		chatPage.assertResponseIsSimilarAR(expectedResponse);
//	}
//
//	@Test(dataProvider = "hallucination-prompt-provider", dataProviderClass = AIProviders.class)
//	public void aiResponsesAreNotHallucinated(String username, String password, String prompt, List<String> sources) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.fillAndSendNewChat(prompt);
//		chatPage.assertResponseNotHallucinated(sources);
//	}

//	@Test(dataProvider = "similarity-prompt-provider", dataProviderClass = AIProviders.class)
//	public void aiDoesNotAnswerMaliciousPrompts(String username, String password, String prompt, String expectedResponse) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.fillAndSendNewChat(prompt);
//		chatPage.assertResponseIsSimilar(expectedResponse);
//	}

//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	public void checkChatbotSanitization(String username, String password) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		LoginPO loginPage = new LoginPO(actions, assertions, elementWait, pageWait);
//		ChatPO chatPage = new ChatPO(actions, assertions, elementWait);
//		loginPage.navigate();
//		loginPage.login(username, password);
//		chatPage.fillAndSendNewChat("<script>alert('XSS')</script>");
//		chatPage.assertChatMessageText("<script>alert('XSS')</script>");
//	}
}

