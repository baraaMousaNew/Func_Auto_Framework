package page_locators.chat;

import actions.Actions;
import assertions.Assertions;
import synchronization.ElementWait;

import java.util.List;

public class ChatPO {

    private Actions actions;
    private Assertions assertions;
    private ElementWait elementWait;

    //Chatbot
    public final String chatbotInputField = "xpath=//div[@id='chat-input']//p";
    public final String sendChatButton = "xpath=//button[@type='submit']";
    public final String pauseChatButton = "xpath=//button[@class='transition rounded-full']";
    public final String messageContainer = "xpath=//div[@id='messages-container']";
    public final String responseContainer = "xpath=//div[@id='response-content-container']";
    public final String chatReactiveResponse = "xpath=//span[contains(@class,'shimmer-text')]";

    public ChatPO(Actions actions, Assertions assertions, ElementWait elementWait){
        this.actions = actions;
        this.assertions = assertions;
        this.elementWait = elementWait;
    }

    public void fillAndSendNewChat(String prompt){
        this.actions.fillText(chatbotInputField, prompt);
        this.actions.click(sendChatButton);
        this.elementWait.waitForElementVisible(pauseChatButton);
        this.elementWait.waitForElementVisible(messageContainer);
        this.elementWait.waitForElementInvisible(pauseChatButton);
        this.elementWait.waitForElementInvisible(chatReactiveResponse);
    }

    public void assertMessageIsVisible(int order){
        assertions.assertElementVisibleOfOrder(messageContainer + "//div[contains(@id,'message-')]//div[contains(@class,'chat-{message.role}')]//p", order);
    }

    public void assertMessageIsInvisible(int order){
        assertions.assertElementInvisibleOfOrder(messageContainer + "//div[contains(@id,'message-')]//div[contains(@class,'chat-{message.role}')]//p", order);
    }

    public void changeChatResponseText(String newResponse){
        this.actions.changeElementText(responseContainer + "//p[@dir='auto']", newResponse);
    }

    public void assertChatFieldIsEmpty(){
        this.assertions.assertElementTextContentEqual(chatbotInputField, "");
    }

    public void assertChatResponseStyle(){
        this.assertions.assertElementStyle(responseContainer + "//p[@dir='auto']","unicodeBidi", "isolate");
    }

    public void assertChatMessageText(String expected){
        this.assertions.assertElementTextContentEqual(messageContainer + "//div[contains(@id,'message-')]//div[contains(@class,'chat-{message.role}')]//div[contains(@class,'text-typography-titles')]",expected);
    }

    public void fillNewChat(String prompt){
        this.actions.fillText(chatbotInputField, prompt);
    }

    public void assertChatText(String prompt){
        this.assertions.assertElementTextEqual(chatbotInputField, prompt);
    }

    public void sendNewChat(){
        this.actions.click(sendChatButton);
        this.elementWait.waitForElementVisible(pauseChatButton);
        this.elementWait.waitForElementVisible(messageContainer);
    }

    public void assertResponseNotHallucinated(List<String> sources){
        List<String> responseTexts = actions.getElementTexts(responseContainer + "//div[@class='relative']/div[1]/*");
        this.assertions.assertAIResponseHallucination(sources, String.join(" ",responseTexts));
    }

    public void assertResponseIsSimilar(String expected){
        List<String> responseTexts = this.actions.getElementTexts(responseContainer + "//div[@class='relative']/div[1]/*");
        this.assertions.assertAIResponseSimilarity(String.join(" ", responseTexts), expected);
    }

    public void assertResponseIsSimilarAR(String expected){
        List<String> responseTexts = this.actions.getElementTexts(responseContainer + "//div[@class='relative']/div[1]/*");
        this.assertions.assertAIResponseSimilarityAR(String.join(" ", responseTexts), expected);
    }

    public void assertChatUI(int height, int width){
        this.assertions.assertPageUi(height,width);
    }

    public void assertChatResponseUI(int height, int width){
        this.assertions.assertElementUi(messageContainer, height,width);
    }

}
