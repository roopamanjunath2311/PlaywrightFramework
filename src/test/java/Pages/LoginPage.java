package Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage
{
    Page page;
    String baseURL;
    private static final String email_label = "Email";
    private static final String password_label = "Password";

    public LoginPage(Page page, String baseURL){
          this.page = page;
          this.baseURL = baseURL;
    }
    public DashboardPage LoginToApplication(){
        page.navigate(baseURL);
        System.out.println(page.title());
        PlaywrightAssertions.assertThat(page).hasTitle("EventHub — Discover & Book Events");
        page.getByLabel(email_label).fill("roopagowda666@gmail.com");
        page.getByLabel(password_label).fill("Revelation89$$");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
        DashboardPage dashboardPage = new DashboardPage(page);
        return dashboardPage;
    }

}
