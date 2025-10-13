package providers;

import config_resources.config.Platform;
import io.qameta.allure.internal.shadowed.jackson.databind.JsonNode;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;
import io.qameta.allure.internal.shadowed.jackson.databind.node.ArrayNode;
import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AIProviders {

    private JsonNode jsonLoader() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File jsonFile = new File(Platform.PlatformProperties.aiTestData);
        return  mapper.readTree(jsonFile);
    }

    @DataProvider(name = "similarity-prompt-provider")
    public Object[][] similarityPrompt(Method method) throws IOException {
        JsonNode rootNode = jsonLoader();
        JsonNode node = rootNode.get("credentials");
        String username = node.get("username").asText();
        String password = node.get("password").asText();
        node = rootNode.get("test_cases");
        for(JsonNode innerNode: node ){
            String testCaseID = innerNode.get("test_case_name").asText();
            String testType = innerNode.get("test_type").asText();
            if(Objects.equals(testCaseID, method.getName()) && Objects.equals(testType, "similarity_check")){
                   return new Object[][]{{username, password, innerNode.get("query").asText(), innerNode.get("reference_response").asText()}};
            }
        }
        throw new RuntimeException("Couldn't find the data of the test case: " + method.getName());
    }

    @DataProvider(name = "hallucination-prompt-provider")
    public Object[][] HallucinationPrompt(Method method) throws IOException {
        JsonNode rootNode = jsonLoader();
        JsonNode node = rootNode.get("credentials");
        String username = node.get("username").asText();
        String password = node.get("password").asText();
        node = rootNode.get("test_cases");
        for(JsonNode innerNode: node ){
            String testCaseID = innerNode.get("test_case_name").asText();
            String testType = innerNode.get("test_type").asText();
            if(Objects.equals(testCaseID, method.getName()) && Objects.equals(testType, "hallucination_check")){
                String query = innerNode.get("query").asText();
                List<String> sources = new ArrayList<>();
                for (JsonNode source:innerNode.get("sources")){
                    sources.add(source.asText());
                }
                return new Object[][]{{username, password, query, sources}};
            }
        }
        throw new RuntimeException("Couldn't find the data of the test case: " + method.getName());
    }

    @DataProvider(name = "login-credentials")
    public Object[][] loginCredentials() throws IOException {
        JsonNode rootNode = jsonLoader();
        rootNode = rootNode.get("credentials");
        String username = rootNode.get("username").asText();
        String password = rootNode.get("password").asText();
        return new Object[][]{{username, password}};
    }
}
