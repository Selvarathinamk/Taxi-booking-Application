package DatabaseConnection;

import Model.Customer;
import java.sql.*;

public class CustomerDB {

    public static Customer getById(int cus_id) throws SQLException {
        Connection con = Dbconnection.Dbconnection();

        String query = "SELECT * FROM Customer WHERE cus_id = ?";
        PreparedStatement st = con.prepareStatement(query);
        st.setInt(1, cus_id);

        ResultSet rs = st.executeQuery();
        if (rs.next()) {
            return new Customer(rs.getInt("cus_id"), rs.getString("cus_name"));
        }

        return null;
    }

    public static Customer insertCustomer(Customer c) throws SQLException {
        Connection con = Dbconnection.Dbconnection();
        String q = "INSERT INTO Customer VALUES (?,?)";
        PreparedStatement st = con.prepareStatement(q);
        st.setInt(1, c.getCusId());
        st.setString(2, c.getName());
        st.executeUpdate();
        return new Customer(c.getCusId(),c.getName());
    }
}
