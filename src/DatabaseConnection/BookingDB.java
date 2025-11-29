package DatabaseConnection;

import Model.Booking;

import java.sql.*;

public class BookingDB {

    public static void insertBooking(Booking b) throws SQLException {
        Connection con = Dbconnection.Dbconnection();
        String q = "INSERT INTO Booking(cus_id, taxi_id, pickup, drop_location, pickup_time,drop_time, earning) " +
                "VALUES (?,?,?,?,?,?,?)";

        PreparedStatement st = con.prepareStatement(q);
        st.setInt(1, b.getCusId());
        st.setInt(2, b.getTaxiId());
        st.setString(3, String.valueOf(b.getPickup()));
        st.setString(4, String.valueOf(b.getDrop()));
        st.setInt(5, b.getPickupTime());
        st.setInt(6,b.getDropTime());
        st.setInt(7, b.getEarning());

        st.executeUpdate();
    }
    public static ResultSet results() throws SQLException {
        Connection con = Dbconnection.Dbconnection();
        String quer="Select * from Booking";
        PreparedStatement st = con.prepareStatement(quer);
        return st.executeQuery();
    }
}
