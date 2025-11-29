package Model;

public class Booking {
    private int bookingId;
    private int cusId;
    private int taxiId;
    private char pickup;
    private char drop;
    private int pickupTime;
    private int dropTime;
    private int earning;

    public Booking(int bookingId, int cusId, int taxiId, char pickup, char drop, int pickupTime, int dropTime,int earning) {
        this.bookingId = bookingId;
        this.cusId = cusId;
        this.taxiId = taxiId;
        this.pickup = pickup;
        this.drop = drop;
        this.pickupTime = pickupTime;
        this.dropTime=dropTime;
        this.earning = earning;
    }

    public int getDropTime() {
        return dropTime;
    }

    public void setDropTime(int dropTime) {
        this.dropTime = dropTime;
    }

    public int getEarning() {
        return earning;
    }

    public void setEarning(int earning) {
        this.earning = earning;
    }

    public int getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(int pickupTime) {
        this.pickupTime = pickupTime;
    }

    public char getDrop() {
        return drop;
    }

    public void setDrop(char drop) {
        this.drop = drop;
    }

    public char getPickup() {
        return pickup;
    }

    public void setPickup(char pickup) {
        this.pickup = pickup;
    }

    public int getTaxiId() {
        return taxiId;
    }

    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }

    public int getCusId() {
        return cusId;
    }

    public void setCusId(int cusId) {
        this.cusId = cusId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }
}
