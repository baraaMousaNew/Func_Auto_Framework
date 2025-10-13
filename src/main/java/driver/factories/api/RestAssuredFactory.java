package driver.factories.api;

import driver.products.integration.RestAssuredAPI;
import driver.products.integration.API;

public class RestAssuredFactory implements IntegrationFactory{


    @Override
    public RestAssuredAPI createRestAssured() {
        return new RestAssuredAPI();
    }
}
