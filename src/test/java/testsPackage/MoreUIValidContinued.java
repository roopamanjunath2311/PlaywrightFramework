package testsPackage;

import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MoreUIValidContinued {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeTest(alwaysRun = true)
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.setDefaultTimeout(5000);
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");
        //PlaywrightAssertions.setDefaultAssertionTimeout(7000);
    }

    @Test
    public void UIControlled(){

        assertThat(page.getByPlaceholder("Hide/Show Example")).isVisible();
        page.locator("#hide-textbox").click();
        assertThat(page.getByPlaceholder("Hide/Show Example")).isHidden();
        //Alerts
        page.onDialog(dialog -> dialog.accept());
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Alert")).click();
        page.waitForTimeout(3000);

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
        //page.waitForTimeout(3000);
        //page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Learning paths")).click();
        FrameLocator framesPage = page.frameLocator("#courses-iframe");
        framesPage.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning paths")).click();
        System.out.println(framesPage.locator(".inner-box h1").textContent());
    }

    @Test
    public void screenShot(){
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pagescreenshot.png")));
        Locator hideshowPage = page.getByPlaceholder("Hide/Show Example");
        hideshowPage.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("locatorscreenshot.png")));

    }
}
