import java.sql.*;

public class AddPassenger {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Airline_Reservation_System", "root", "1234");

        String sql = "insert into passengers (name, email) values (?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "Bob Marley");
        ps.setString(2, "bob@email.com");

        ps.executeUpdate();
        System.out.println("Passenger Added!");

        con.close();
    }
}