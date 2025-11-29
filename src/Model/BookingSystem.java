package Model;

import DatabaseConnection.*;
import Model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

import java.util.*;

public class BookingSystem {
    Scanner sc=new Scanner(System.in);

    public static int calculateEarning(char pickup, char drop) {
        int distance = Math.abs(drop - pickup) * 15;
        return 100 + (distance - 5) * 10;
    }

    public static Taxi findTaxi(List<Taxi> taxis, char pickup, int pickupTime) {
        Taxi bestTaxi = null;
        int minDistance = Integer.MAX_VALUE;

        for (Taxi t : taxis) {
            if (t.getFreeTime() <= pickupTime) {
                int distance = Math.abs(t.getCurrentLocation() - pickup);
                if (distance < minDistance) {
                    minDistance = distance;
                    bestTaxi = t;
                }
            }
        }
        return bestTaxi;
    }

    public static void book(int cusId, char pickup, char drop, int pickupTime) throws Exception {
        Scanner sc=new Scanner(System.in);
        Customer cus = CustomerDB.getById(cusId);
        if (cus == null)
        {
            String name=sc.next();
            cus=CustomerDB.insertCustomer(new Customer(cusId,name));
        }

        List<Taxi> taxis = TaxiDB.getAllTaxis();
        Taxi chosenTaxi = findTaxi(taxis, pickup, pickupTime);

        if (chosenTaxi == null) {
            System.out.println("No taxi available!");
            return;
        }
        int droptime=pickupTime+Math.abs(pickup-drop);

        int earning = calculateEarning(pickup, drop);

        Booking b = new Booking(0, cusId, chosenTaxi.getTaxiId(), pickup, drop, pickupTime,droptime, earning);
        BookingDB.insertBooking(b);

        chosenTaxi.setCurrentLocation(drop);
        chosenTaxi.setFreeTime(pickupTime + Math.abs(pickup - drop));
        TaxiDB.updateTaxi(chosenTaxi);

        System.out.println("Taxi " + chosenTaxi.getTaxiId() + " booked successfully!");
        System.out.println("-----------------------------xxxxxxxxxxxxxxxxxxx------------------------------------------");
    }
}
