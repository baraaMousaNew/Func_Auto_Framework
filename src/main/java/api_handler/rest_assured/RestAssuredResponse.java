package api_handler.rest_assured;

import api_handler.Responses;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class RestAssuredResponse implements Responses<Response> {

    private Response response;

    // Extracted data storage
    private int statusCode;
    private String responseBody;
    private Map<String, String> headers ;
    private Map<String, Object> extractedData;
    private JsonPath jsonPath;

    public RestAssuredResponse(){
        this.headers = new HashMap<>();
        this.extractedData = new HashMap<>();
    }

    public void setResponse(Response response){
        this.response = response;
    }

    @Override
    public String extractString(String jsonPath, String key) {
        String value = this.response.jsonPath().getString(jsonPath);
        extractedData.put(key, value);
        return value;
    }


}
