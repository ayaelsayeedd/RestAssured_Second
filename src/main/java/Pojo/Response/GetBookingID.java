package Pojo.Response;

import Pojo.CommonClasses.BookingID;

import java.util.List;

public class GetBookingID {
    private List<BookingID>bookingID;

    public void setBookingID(List<BookingID> bookingID) {
        this.bookingID = bookingID;
    }

    public List<BookingID> getBookingID() {
        return bookingID;
    }
}
