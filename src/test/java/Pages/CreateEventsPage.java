package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CreateEventsPage {

    Page page;


    public CreateEventsPage(Page page){
        this.page = page;
    }

    public void goTo(){
        page.locator("#nav-events").click();
    }
    public void waitForEventstoLoad()
 {
     Locator eventCards = page.getByTestId("event-card");
     assertThat(eventCards.first()).isVisible();
 }

    }

