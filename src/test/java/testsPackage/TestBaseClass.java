package testsPackage;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestBaseClass {


    Playwright playwright;
    Browser browser;
    Page page;
    String baseURL;

    @BeforeTest
    public void setup() throws IOException {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);
        String browserName = prop.getProperty("browser");
        //String browserName = System.getProperty("browser")!=null ? System.getProperty("browser"):
                //prop.getProperty("browser");

        playwright = Playwright.create();
        if("firefox".equals(browserName)){
            browser = playwright.firefox().launch();
        } else if ("safari".equals(browserName)) {
            browser = playwright.webkit().launch();

        }
        else {
            //browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser=playwright.chromium().launch();
        }

        page = browser.newPage();
        page.setDefaultTimeout(5000);
        baseURL = prop.getProperty("qa.base_url");

        //PlaywrightAssertions.setDefaultAssertionTimeout(7000);

    }

}
