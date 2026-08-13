package testsPackage;

import Pages.AdminEventsPage;
import Pages.CreateEventsPage;
import Pages.DashboardPage;
import Pages.LoginPage;
import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildTest extends TestBaseClass {


    @Test(description = "Creat Event - book that event and verify if successfully booked")
    public void DemoTest() {


        LoginPage loginPage = new LoginPage(page, baseURL);
        DashboardPage dashboardPage = loginPage.LoginToApplication();
        dashboardPage.waitForEventsToLoad();

        //step 1 - Create Event from admin page

        AdminEventsPage adminEventsPage = new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.creatEvent("QA Summit Rahul", "QA meet ups","Concert", "Test City",
                "Test Venue", "2026-12-29T21:39", "100", "50");


        CreateEventsPage createEventsPage = new CreateEventsPage(page);
        createEventsPage.goTo();


        Locator eventCards = page.getByTestId("event-card");
        assertThat(eventCards.first()).isVisible();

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

        PlaywrightAssertions.assertThat(page.getByText("Your tickets are reserved.")).isVisible();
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

