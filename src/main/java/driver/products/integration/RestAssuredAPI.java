package driver.products.integration;

import config_resources.config.Platform;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class RestAssuredAPI implements API<RequestSpecification> {


    @Override
    public RequestSpecification initiate() {
        return given().baseUri(Platform.PlatformProperties.apiHost).header("content-type","application/json");
    }
}
