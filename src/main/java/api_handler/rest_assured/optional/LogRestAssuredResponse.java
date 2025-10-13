package api_handler.rest_assured.optional;

import api_handler.Responses;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

public class LogRestAssuredResponse implements Responses<Response> {

    private final Responses<Response> responses;

    public LogRestAssuredResponse(Responses<Response> responses) {
        this.responses = responses;
    }

    @Override
    public void setResponse(Response response) {
        Allure.addAttachment("Set Response", "text/plain", "Set response from API");
        this.responses.setResponse(response);
    }

    @Override
    public String extractString(String jsonPath, String key) {
        Allure.addAttachment("Extract string from response", "text/plain", "Extract string from response\n" + "Path: " + jsonPath + "\nSave with key: " + key);
        return this.responses.extractString(jsonPath, key);
    }
}
