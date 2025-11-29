import DatabaseConnection.BookingDB;
import DatabaseConnection.CustomerDB;
import DatabaseConnection.TaxiDB;
import Model.BookingSystem;
import Model.Customer;
import Model.Taxi;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        outer:
        while(true){
        while(true){
            System.out.println("1.Add Customer");
            System.out.println("2.Show Customer");
            System.out.println("3.Show Taxi");
            System.out.println("4.Book Taxi");
            System.out.println("5.Show History of Booking");
            int choice =sc.nextInt();
            switch (choice) {
                case 1:
                    String name = sc.next();
                    int id = sc.nextInt();
                    CustomerDB.insertCustomer(new Customer(id, name));
                    System.out.println("Coustomer added Successfully");
                    break;
                case 2:
                    System.out.println("Coustomer Details : ");
                    System.out.println("Provide Your Id");
                    int cid = sc.nextInt();
                    Customer c = CustomerDB.getById(cid);
                    System.out.println("Customer Id : " + c.getCusId() + "  |  " + "Customer name : " + c.getName());
                    break;
                case 3:
                    System.out.println("Taxi Details : ");
                    List<Taxi> t = TaxiDB.getAllTaxis();
                    for (Taxi t1 : t) {
                        System.out.print("Taxi Id : " + t1.getTaxiId() + "  CurrentLocation : " + t1.getCurrentLocation() + "  FreeTime : " + t1.getFreeTime());
                        System.out.println();
                    }
                    break;
                case 4:
                    System.out.println("Book Your Travell");
                    BookingSystem books = new BookingSystem();
                    System.out.println("Enter the customer Id:");
                    int cus_id = sc.nextInt();
                    System.out.println("Enter the Pickup place (A-F):");
                    char pickup = sc.next().charAt(0);
                    System.out.println("Enter the Drop place (A-F):");
                    char drop = sc.next().charAt(0);
                    System.out.println("Enter the Pickup time (1 to 12):");
                    int pickuptime = sc.nextInt();
                    books.book(cus_id, pickup, drop, pickuptime);
                    break;
                case 5:
                    System.out.println("Booking history :");
                    ResultSet rs = BookingDB.results();
                    while (rs.next()) {
                        System.out.println();
                        System.out.print("Booking Id : " + rs.getInt(1) + "  |  ");
                        System.out.print("Customer Id : " + rs.getInt(2) + "  |  ");
                        System.out.print("Taxi Id : " + rs.getInt(3) + "  |  ");
                        System.out.print("PickUp Location : " + rs.getString(4) + "  |  ");
                        System.out.print("Drop Location : " + rs.getString(5) + "  |  ");
                        System.out.print("PickUp Time : " + rs.getInt(6) + "  |  ");
                        System.out.print("Drop Time : " + rs.getInt(7) + "  |  ");
                        System.out.print("Earningd : " + rs.getInt(8) + "  |  ");
                        System.out.println();
                        System.out.println();
                    }
                    break;
                default:
                    System.out.println("Thank for visiting");
                    break outer;
            }
            }
        }
    }
}
