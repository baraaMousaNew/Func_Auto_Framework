package page_locators.login;

import actions.Actions;
import assertions.Assertions;
import config_resources.config.Platform;
import synchronization.ElementWait;
import synchronization.PageWait;

public class LoginPO {

    private Actions actions;
    private Assertions assertions;
    private ElementWait elementWait;
    private PageWait pageWait;

    private final String emailLoginButton = "xpath=//button[text()='Log in with email']";
    private final String emailField = "id=email";
    private final String passwordField = "id=password";
    private final String loginSubmitButton = "xpath=//button[@type='submit']";
    private final String newChatButton = "xpath=//div[@id='sidebar']//a[@id='sidebar-new-chat-button']";
    private final String chatTextField = "id=chat-input";
    private final String pagePath = "/";

    public LoginPO(Actions actions, Assertions assertions, ElementWait elementWait, PageWait pageWait){
        this.actions = actions;
        this.assertions = assertions;
        this.elementWait = elementWait;
        this.pageWait = pageWait;
    }

    public void navigate(){
        this.actions.navigate(Platform.PlatformProperties.baseUrl + pagePath);
    }

    public void login(String email, String password){
        this.actions.click(emailLoginButton);
        this.actions.fillText(emailField, email);
        this.actions.fillText(passwordField,password);
        this.actions.click(loginSubmitButton);
    }

    public void assertUserLoggedIn(){
        this.pageWait.waitPageFullyLoad();
        this.assertions.assertElementVisible(newChatButton);
        this.assertions.assertElementVisible(chatTextField);
    }
}
