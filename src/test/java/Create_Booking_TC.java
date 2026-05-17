import Pojo.CommonClasses.Booking;
import Pojo.CommonClasses.bookingdates;
import Pojo.Request.Create_Booking_Request;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Create_Booking_TC extends Base {
    @Test
    public void Create_Booking_with_valid_credentials()
    {
        Create_Booking_Request BookingRequest=new Create_Booking_Request();
        bookingdates BookingDate=new bookingdates();
        BookingDate.setCheckin("2025-02-05");
        BookingDate.setCheckout("2026-12-15");


        BookingRequest.setfirstname("Aya");
        BookingRequest.setLastname("Elsayed");
        BookingRequest.settotalprice(5555);
        BookingRequest.setdepositpaid(true);
        BookingRequest.setbookingDate(BookingDate);
        BookingRequest.setadditionalneeds("Breakfast");

        given().header("Content-Type","application/json")
                .header("Accept","application/json")
                .body(BookingDate);
       // Assert.assertEquals();
    }
}
