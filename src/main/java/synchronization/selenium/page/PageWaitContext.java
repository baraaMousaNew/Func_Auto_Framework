package synchronization.selenium.page;

import config_resources.config.Platform;

import java.util.Objects;

public class PageWaitContext {

    private static PageWait pageWait;

    public static PageWait getPageWait(){
        if(Objects.isNull(pageWait)){
            pageWait = initializePageWait();
        }
        return pageWait;
    }

    private static synchronized PageWait initializePageWait(){
        if(Objects.isNull(pageWait)){
            if(Objects.equals(Platform.PlatformProperties.productFramework, FrameworksEnum.REACT.label)){
                pageWait = new ReactPageWait();
            } else if (Objects.equals(Platform.PlatformProperties.productFramework, FrameworksEnum.ANGULAR.label)) {
                pageWait = new AngularPageWait();
            } else if (Objects.equals(Platform.PlatformProperties.productFramework, FrameworksEnum.NEXT_JS.label)) {
                pageWait = new NextJSPageWait();
            }else {
                pageWait = new NoPageWait();
            }
        }
        return pageWait;
    }
}
