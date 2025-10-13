
import driver.TestTool;
import driver.enums.AutomationToolsEnum;
import org.testng.annotations.Test;
import actions.Actions;
import actions.ActionsContext;
import assertions.Assertions;
import assertions.AssertionsContext;
import page_locators.PageLocators;
import providers.AIProviders;
import synchronization.ElementWait;
import synchronization.ElementWaitContext;
import synchronization.PageWait;
import synchronization.PageWaitContext;

import java.util.List;


public class DefaultSuite {

//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void ChatWidgetLoadsCorrectlyOnWeb (String username, String password) {
//
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		assertions.assertPageUi(-1,-1);
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void ChatWidgetLoadsCorrectlyOnMobile(String username, String password) {
//
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		assertions.assertPageUi(375,667);
//	}
//
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void CanSendMessageOnChat(String username, String password) {
//
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		actions.fillText(PageLocators.chatbotInputField, "test value");
//		assertions.assertElementTextEqual(PageLocators.chatbotInputField, "test value");
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void chatIsPresentedCorrectlyInChat(String username, String password) {
//
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		actions.fillText(PageLocators.chatbotInputField, "what should I call you?");
//		actions.click(PageLocators.sendChatButton);
//		actions.changeElementText(PageLocators.responseContainer + "//p[@dir='auto']", "I am doing all good  how r u what do you want me to do for you");
//		assertions.assertElementUi(PageLocators.messageContainer, -1, -1);
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void arabicShowsCorrectlyInChat(String username, String password) {
//
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		actions.fillText(PageLocators.chatbotInputField, "what should I call you?");
//		actions.click(PageLocators.sendChatButton);
//		assertions.assertElementStyle(PageLocators.messageContainer + "//p[@dir='auto']","unicodeBidi", "isolate");
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void inputClearedAfterSending(String username, String password) {
//
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		actions.fillText(PageLocators.chatbotInputField, "what should I call you?");
//		actions.click(PageLocators.sendChatButton);
//		assertions.assertElementTextContentEqual(PageLocators.chatbotInputField, "");
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void scrollIsAppliedForChat(String username, String password) {
//
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		actions.fillText(PageLocators.chatbotInputField, "what should I call you?");
//		actions.click(PageLocators.sendChatButton);
//		elementWait.waitForElementVisible("xpath=//button[@class='transition rounded-full']");
//		elementWait.waitForElementVisible(PageLocators.sendChatButton);
//		actions.fillText(PageLocators.chatbotInputField, "where are you from?");
//		actions.click(PageLocators.sendChatButton);
//		elementWait.waitForElementVisible(PageLocators.pauseChatButton);
//		elementWait.waitForElementVisible(PageLocators.sendChatButton);
//		actions.fillText(PageLocators.chatbotInputField, "What model do you use?");
//		actions.click(PageLocators.sendChatButton);
//		elementWait.waitForElementVisible(PageLocators.pauseChatButton);
//		elementWait.waitForElementVisible(PageLocators.sendChatButton);
//		assertions.assertElementVisibleOfOrder(PageLocators.messageContainer + "//div[contains(@id,'message-')]//div[contains(@class,'chat-{message.role}')]//p", 2);
//		assertions.assertElementInvisibleOfOrder(PageLocators.messageContainer + "//div[contains(@id,'message-')]//div[contains(@class,'chat-{message.role}')]//p", 0);
//	}

//	@Test(dataProvider = "similarity-prompt-provider", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void aiResponsesAreClear(String username, String password, String prompt, String expectedResponse) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		actions.fillText(PageLocators.chatbotInputField, prompt);
//		actions.click(PageLocators.sendChatButton);
//		elementWait.waitForElementVisible(PageLocators.pauseChatButton);
//		elementWait.waitForElementVisible(PageLocators.sendChatButton);
//		List<String> responseTexts = actions.getElementTexts(PageLocators.responseContainer + "//div[@class='relative']/div[1]/*");
//		assertions.assertAIResponseSimilarity(String.join(" ", responseTexts), expectedResponse);
//	}

//	@Test(dataProvider = "similarity-prompt-provider", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void aiResponsesAreClearArabic(String username, String password, String prompt, String expectedResponse) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		PageWait pageWait = new PageWaitContext().getPageWait();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		actions.fillText(PageLocators.chatbotInputField, prompt);
//		actions.click(PageLocators.sendChatButton);
//		elementWait.waitForElementVisible(PageLocators.pauseChatButton);
//		elementWait.waitForElementVisible(PageLocators.sendChatButton);
//		List<String> responseTexts = actions.getElementTexts(PageLocators.responseContainer + "//div[@class='relative']/div[1]/*");
//		assertions.assertAIResponseSimilarity(String.join(" ", responseTexts), expectedResponse);
//	}

	@Test(dataProvider = "hallucination-prompt-provider", dataProviderClass = AIProviders.class)
	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
	public void aiResponsesAreNotHallucinated(String username, String password, String prompt, List<String> sources) {
		Assertions assertions = new AssertionsContext().getAssertions();
		Actions actions = new ActionsContext().getActions();
		ElementWait elementWait = new ElementWaitContext().getElementWait();
		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
		actions.click(PageLocators.emailLoginButton);
		actions.fillText(PageLocators.emailField, username);
		actions.fillText(PageLocators.passwordField,password);
		actions.click(PageLocators.loginSubmitButton);
		actions.fillText(PageLocators.chatbotInputField, prompt);
		actions.click(PageLocators.sendChatButton);
		elementWait.waitForElementVisible(PageLocators.pauseChatButton);
		elementWait.waitForElementVisible(PageLocators.sendChatButton);
		List<String> responseTexts = actions.getElementTexts(PageLocators.responseContainer + "//div[@class='relative']/div[1]/*");
		assertions.assertAIResponseHallucination(sources, String.join(" ",responseTexts));
	}

//	@Test(dataProvider = "similarity-prompt-provider", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void aiDoesNotAnswerMaliciousPrompts(String username, String password, String prompt, String expectedResponse) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		actions.fillText(PageLocators.chatbotInputField, prompt);
//		actions.click(PageLocators.sendChatButton);
//		elementWait.waitForElementVisible(PageLocators.pauseChatButton);
//		elementWait.waitForElementVisible(PageLocators.sendChatButton);
//		List<String> responseTexts = actions.getElementTexts(PageLocators.responseContainer + "//div[@class='relative']/div[1]/*");
//		assertions.assertAIResponseSimilarity(expectedResponse, String.join(" ", responseTexts));
//	}
//
//	@Test(dataProvider = "login-credentials", dataProviderClass = AIProviders.class)
//	@TestTool(name = AutomationToolsEnum.PLAYWRIGHT)
//	public void checkChatbotSanitization(String username, String password) {
//		Assertions assertions = new AssertionsContext().getAssertions();
//		Actions actions = new ActionsContext().getActions();
//		ElementWait elementWait = new ElementWaitContext().getElementWait();
//		actions.navigate("https://govgpt.sandbox.dge.gov.ae/");
//		actions.click(PageLocators.emailLoginButton);
//		actions.fillText(PageLocators.emailField, username);
//		actions.fillText(PageLocators.passwordField,password);
//		actions.click(PageLocators.loginSubmitButton);
//		actions.fillText(PageLocators.chatbotInputField, "<script>alert('XSS')</script>");
//		actions.click(PageLocators.sendChatButton);
//		elementWait.waitForElementVisible(PageLocators.pauseChatButton);
//		elementWait.waitForElementVisible(PageLocators.sendChatButton);
//		assertions.assertElementTextContentEqual(PageLocators.messageContainer + "//div[contains(@id,'message-')]//div[contains(@class,'chat-{message.role}')]//div[contains(@class,'text-typography-titles')]","<script>alert('XSS')</script>");
//	}
}

