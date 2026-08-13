package testsPackage;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

public class APITest {

    @Test
    public void e2eAPITest(){

        HashMap<Object, Object> loginPayload = new HashMap<>();
        loginPayload.put("email", "roopagowda666@gmail.com");
        loginPayload.put("password", "Revelation89$$");

        Playwright playwright = Playwright.create();
        APIRequestContext apiRequest = playwright.request().newContext();
        APIResponse loginResponse = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login",
                RequestOptions.create().setData(loginPayload));

        Assert.assertTrue(loginResponse.ok());
        System.out.println(loginResponse.text());

        String token = JsonPath.read(loginResponse.text(),"$.token");
        System.out.println("Login success token " +token);

        //Create Event
        String eventTitle = "Playwright event Testing";

        HashMap<Object, Object> createEventPayload = new HashMap<>();
        createEventPayload.put("title", eventTitle);
        createEventPayload.put("description", "API Details");
        createEventPayload.put("category", "API Conference");
        createEventPayload.put("venue", "5th avenue");
        createEventPayload.put("city", "New York");
        createEventPayload.put("eventDate", "2026-09-03T11:23:00.000Z");
        createEventPayload.put("price", "100");
        createEventPayload.put("totalSeats", "400");

        APIResponse eventResponse = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization","Bearer " +token).
                setData(createEventPayload));

        Assert.assertTrue(eventResponse.ok(), "Event created successfully");

        int eventID = JsonPath.read(eventResponse.text(), "$.data.id");
        System.out.println("Event got created and ID is " +eventID);

        APIResponse retrieveEvents = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setQueryParam("page","1").
                        setQueryParam("limit","12").
                        setHeader("Authorization","Bearer " +token));

        Assert.assertTrue(retrieveEvents.ok(), "Retreival of Event happened successfully");
        System.out.println(retrieveEvents.text());

        List<Integer> allEventIds = JsonPath.read(retrieveEvents.text(), "$.data[*].id");
        System.out.println("All Event id " + allEventIds);

        Assert.assertTrue(allEventIds.contains(eventID),
                "Created event should appear in the events");

        APIResponse deleteResponse = apiRequest.delete("https://api.eventhub.rahulshettyacademy.com/api/events/"+eventID,
                RequestOptions.create().setHeader("Authorization","Bearer " +token));

        Assert.assertTrue(deleteResponse.ok());

        //Verify if deletion is successfull - Do get method call again
        APIResponse retrieveEventsafterDeletion = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setQueryParam("page","1").
                        setQueryParam("limit","12").
                        setHeader("Authorization","Bearer " +token));

        Assert.assertTrue(retrieveEventsafterDeletion.ok(), "Retreival of Event happened successfully");
        System.out.println(retrieveEventsafterDeletion.text());

        List<Integer> allEventIdsDeletion = JsonPath.read(retrieveEvents.text(), "$.data[*].id");
        System.out.println("All Event id after deletion" + allEventIdsDeletion);

        Assert.assertTrue(allEventIdsDeletion.contains(eventID),
                "Created event should appear in the events");









    }

}
