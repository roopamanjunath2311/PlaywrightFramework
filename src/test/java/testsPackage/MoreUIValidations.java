package testsPackage;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MoreUIValidations
{
    Playwright playwright;
    Browser browser;
    BrowserContext browserContextA;
    Page page;

    //Page pageB;

    @BeforeTest
    public void setupValidation(){
       playwright =  Playwright.create();
       browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
       //incognito
        browserContextA = browser.newContext();

        //browserContextA.tracing().start(new Tracing.StartOptions().
                //setScreenshots(true).
                //setSnapshots(true).
                //setSources(true));

        page = browserContextA.newPage();
        page.setDefaultTimeout(5000);
        page.navigate("https://rahulshettyacademy.com/loginpagePractise/");



    }
    @Test
    public void childWindow(){
        Locator blinkingText = page.locator(".blinkingText");
        Page childPage =  browserContextA.waitForPage(()-> blinkingText.first().click());
        childPage.waitForLoadState();
        String childText = childPage.locator(".red").textContent();
        System.out.println("childText " +childText);
        String emailId = childText.split("at ")[1].split(" ")[0];
        System.out.println("emailId " +emailId);
        //Please email us at mentor@rahulshettyacademy.com with below template to receive response , so
        //mentor@rahulshettyacademy.com with below template to receive response is splited.
        page.getByLabel("Username:").fill(emailId);
        System.out.println(page.getByLabel("Username:").inputValue());
        page.waitForTimeout(8000);



    }
    @Test
public void UIControls(){
        Locator userRdBtn  = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("User"));
        userRdBtn.click();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay")).click();
        Assert.assertTrue(userRdBtn.isChecked());

        Locator checkboxTerms = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I agree to the terms and conditions"));
        checkboxTerms.check();
        Assert.assertTrue(checkboxTerms.isChecked());

        page.getByRole(AriaRole.COMBOBOX).selectOption("Teacher");
        page.waitForTimeout(5000);
}

//@AfterMethod()
   /* public void tearDown(){
        browserContextA.tracing().stop(new Tracing.StopOptions().
                setPath(Paths.get("trace.zip")));}*/


}
