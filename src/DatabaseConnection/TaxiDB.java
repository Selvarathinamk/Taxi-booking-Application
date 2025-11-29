package DatabaseConnection;

import Model.Taxi;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaxiDB {

    public static List<Taxi> getAllTaxis() throws SQLException {
        Connection con = Dbconnection.Dbconnection();
        List<Taxi> taxis = new ArrayList<>();

        String q = "SELECT * FROM Taxi";
        PreparedStatement st = con.prepareStatement(q);
        ResultSet rs = st.executeQuery();

        while (rs.next()) {
            taxis.add(new Taxi(
                    rs.getInt("taxi_id"),
                    rs.getString("current_location").charAt(0),
                    rs.getInt("free_time")
            ));
        }
        return taxis;
    }

    public static void updateTaxi(Taxi t) throws SQLException {
        Connection con = Dbconnection.Dbconnection();
        String q = "UPDATE Taxi SET current_location=?, free_time=? WHERE taxi_id=?";
        PreparedStatement st = con.prepareStatement(q);
        st.setString(1, String.valueOf(t.getCurrentLocation()));
        st.setInt(2, t.getFreeTime());
        st.setInt(3, t.getTaxiId());
        st.executeUpdate();
    }
}
