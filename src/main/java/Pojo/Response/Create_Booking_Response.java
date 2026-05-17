package Pojo.Response;

import Pojo.CommonClasses.Booking;
import Pojo.CommonClasses.bookingdates;

public class Create_Booking_Response {

    private int BookingID;
    private Booking booking;

    public int getbookingID() {
        return BookingID;
    }

    public void setbookingID(int bookingID) {
        BookingID = bookingID;
    }

    public Booking getbooking() {
        return booking;
    }

    public void setbooking(Booking booking) {
        this.booking = booking;
    }
}
