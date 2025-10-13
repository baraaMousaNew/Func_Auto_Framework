package page_locators;

public class PageLocators {

    //Login
    public static final String emailLoginButton = "xpath=//button[text()='Log in with email']";
    public static final String emailField = "id=email";
    public static final String passwordField = "id=password";
    public static final String loginSubmitButton = "xpath=//button[@type='submit']";

    //Chatbot
    public static final String chatbotInputField = "xpath=//div[@id='chat-input']//p";
    public static final String sendChatButton = "xpath=//button[@type='submit']";
    public static final String pauseChatButton = "xpath=//button[@class='transition rounded-full']";
    public static final String messageContainer = "xpath=//div[@id='messages-container']";
    public static final String responseContainer = "xpath=//div[@id='response-content-container']";

}
