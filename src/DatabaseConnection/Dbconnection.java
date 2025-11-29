package DatabaseConnection;

import Model.Customer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection{
      public static final String url="jdbc:mysql://localhost:3306/Taxibookingapp";
       public static final String username="root";
       public static final String password="Selva@143";
           public static Connection Dbconnection() throws SQLException {
            return DriverManager.getConnection(url,username,password);
    }
}
