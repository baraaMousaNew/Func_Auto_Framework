package locators.centralized;

import org.testng.Assert;
import org.yaml.snakeyaml.Yaml;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class CentralizedLocators {

    private static final Map<String, String> locators = new ConcurrentHashMap<>();

    private static volatile CentralizedLocators instance;

    public CentralizedLocators() {
        initialize();
    }

    public static CentralizedLocators getInstance(){
        if(instance == null){
            synchronized (CentralizedLocators.class){
                if(instance == null){
                    instance = new CentralizedLocators();
                }
            }
        }
        return instance;
    }

    private synchronized void initialize(){
        if(locators.isEmpty()){
            Yaml yaml = new Yaml();
            InputStream inputStream = this.getClass().getClassLoader().
                    getResourceAsStream("locators/locators_file.yml");
            Map<String,String> values = yaml.load(inputStream);
            locators.putAll(values);
        }
    }

    public String getLocator(String key){
        if(locators.isEmpty()){
            initialize();
        }
        String locator_value = locators.get(key);
        if(Objects.isNull(locator_value)){
            Assert.fail("Locator is not found in YAML file: " + key);
        }
        return locator_value;
    }

}
