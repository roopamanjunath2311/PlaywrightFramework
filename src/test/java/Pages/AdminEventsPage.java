package Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class AdminEventsPage {

    Page page;
    private static final String TITLE_EVENT = "#event-title-input";
    private static final String TITLE_DESCRIPTION = "#admin-event-form textarea";
    private static final String TITLE_CATEGORY = "Category";
    private static final String TITLE_CITY = "City";
    private static final String TITLE_VENUE = "Venue";
    private static final String TITLE_DATETIME = "Event Date & Time";
    private static final String TITLE_PRICE = "Price";
    private static final String TITLE_SEATS = "Total Seats";
    private static final String ADD_EVENTBUTTON= "#add-event-btn";

    public AdminEventsPage(Page page) {
        this.page = page;
    }

    public void goTo() {
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }

    public void creatEvent(String title, String description, String category, String city,String venue,String datetime,
                           String price, String seats) {
        page.locator(TITLE_EVENT).fill(title);
        page.locator(TITLE_DESCRIPTION).fill(description);
        page.getByLabel(TITLE_CATEGORY).selectOption(category);
        page.getByLabel(TITLE_CITY).fill(city);
        page.getByLabel(TITLE_VENUE).fill(venue);
        page.getByLabel(TITLE_DATETIME).fill(datetime);
        page.getByLabel(TITLE_PRICE).fill(price);
        page.getByLabel(TITLE_SEATS).fill(seats);

        page.locator(ADD_EVENTBUTTON).click();
        //Check if event created
        PlaywrightAssertions.assertThat(page.getByText("Event created!")).isVisible();
    }
}