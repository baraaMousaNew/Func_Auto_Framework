package api_handler;

import api_handler.rest_assured.RestAssuredResponse;
import api_handler.rest_assured.optional.LogRestAssuredResponse;
import driver.DriverManager;
import driver.enums.AutomationToolsEnum;

import java.util.Objects;

public class ResponseContext {


    private Responses response;

    public Responses getResponse() {
        if(Objects.isNull(response)){
            response = initializeResponse();
        }
        return response;
    }

    private Responses initializeResponse(){
        if(Objects.isNull(response)){
            if(Objects.equals(DriverManager.getTool(), AutomationToolsEnum.REST_ASSURED)){
                response = new LogRestAssuredResponse(new RestAssuredResponse());
            } else {
                throw new UnsupportedOperationException("Unsupported tool value in platform property file");
            }
        }
        return response;
    }
}
