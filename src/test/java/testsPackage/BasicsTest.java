package testsPackage;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicsTest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeTest
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.setDefaultTimeout(5000);
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);
    }

    @Test(description = "Creat Event - book that event and verify if successfully booked")
    public void DemoTest() {


        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        page.getByLabel("Email").fill("roopagowda666@gmail.com");
        page.getByLabel("Password").fill("Revelation89$$");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        //step 1 - Create Event from admin page
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
        page.locator("#event-title-input").fill("QA Summit Rahul");
        page.locator("#admin-event-form textarea").fill("QA meet ups");
        page.getByLabel("Category").selectOption("Concert");
        page.getByLabel("City").fill("Test City");
        page.getByLabel("Venue").fill("Test Venue");
        page.getByLabel("Event Date & Time").fill("2026-12-29T21:39");
        page.getByLabel("Price ($)").fill("100");
        page.getByLabel("Total Seats").fill("50");
        page.locator("#add-event-btn").click();
        //Check if event created
        assertThat(page.getByText("Event created!")).isVisible();

        //Step - Check if event created successfully in events
        page.locator("#nav-events").click();
        Locator eventCards = page.getByTestId("event-card");
        //System.out.println("event count " +eventCards.count());
        //Visibility of the card we added now
        Locator targetedCard = eventCards.filter(new Locator.FilterOptions().setHasText("QA Summit Rahul"));
        System.out.println("Target card " + targetedCard);
        assertThat(targetedCard).isVisible();
        String seats = targetedCard.getByText("seats").innerText();
        System.out.println("Seats " + seats);
        int seatNumberBefore = Integer.parseInt(seats.split(" ")[0]);
        System.out.println("Seats before booking in int form " + seatNumberBefore);
        targetedCard.getByTestId("book-now-btn").click();
        // Fill to book tickets and confirm booking
        page.getByLabel("Full Name").fill("Test Student");
        page.getByLabel("Email").fill("teststudent@gmail.com");
        page.getByPlaceholder("+91 98765 43210").fill("9876543210");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
        String bookingRef = page.locator(".booking-ref").innerText();
        System.out.println("bookingRef " + bookingRef);
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();

        Locator bookingIds = page.locator("#booking-card");
        Locator targetBookingCard = bookingIds.filter(new Locator.FilterOptions().setHasText(bookingRef));
        assertThat(targetBookingCard).isVisible();

        //seat counts check  , first go back to event page
        page.locator("#nav-events").click();
        page.waitForTimeout(2000);
        Locator eventCardsAfterBooking = page.getByTestId("event-card");
        Locator targetedCardAfterBooking = eventCardsAfterBooking.filter(new Locator.FilterOptions().setHasText("QA Summit Rahul"));
        assertThat(targetedCardAfterBooking).isVisible();
        String seatsAfterBooking = targetedCardAfterBooking.getByText("seats").innerText();
        System.out.println("Seats after booking" + seatsAfterBooking);

        //44 seats available
        int seatNumberAfter = Integer.parseInt(seatsAfterBooking.split(" ")[0]);
        System.out.println("Seats after booking in int form " + seatNumberAfter);
        Assert.assertTrue(seatNumberBefore > seatNumberAfter);
    }
}

