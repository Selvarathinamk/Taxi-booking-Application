package Model;

public class Taxi {
    private int taxiId;
    private char currentLocation;
    private int freeTime;

    public Taxi(int taxiId, char currentLocation, int freeTime) {
        this.taxiId = taxiId;
        this.currentLocation = currentLocation;
        this.freeTime = freeTime;
    }

    public int getTaxiId() {
        return taxiId;
    }

    public char getCurrentLocation() {
        return currentLocation;
    }

    public int getFreeTime() {
        return freeTime;
    }

    public void setCurrentLocation(char loc) {
        this.currentLocation = loc;
    }

    public void setFreeTime(int time) {
        this.freeTime = time;
    }
}
