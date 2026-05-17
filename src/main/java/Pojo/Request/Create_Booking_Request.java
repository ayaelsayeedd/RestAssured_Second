package Pojo.Request;

import Pojo.CommonClasses.bookingdates;

public class Create_Booking_Request {
    private String firstname;
    private String lastname;
    private int totalprice;
    private boolean depositpaid;
    private bookingdates BookingDate;
    private String additionalneeds;

    public String getFirstname() {
        return firstname;
    }

    public String getlastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public int gettotalprice() {
        return totalprice;
    }

    public void settotalprice(int totalprice) {
        this.totalprice = totalprice;
    }

    public boolean isdepositpaid() {
        return depositpaid;
    }

    public void setdepositpaid(boolean depositpaid) {
        this.depositpaid = depositpaid;
    }

    public bookingdates getbookingDate() {
        return BookingDate;
    }

    public void setbookingDate(bookingdates bookingDate) {
        BookingDate = bookingDate;
    }

    public String getadditionalneeds() {
        return additionalneeds;
    }

    public void setadditionalneeds(String additionalneeds) {
        this.additionalneeds = additionalneeds;
    }

    public void setfirstname(String firstname) {
        this.firstname = firstname;
    }
}
