import java.sql.*;
public class CreateARS {
	
	public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Airline_Reservation_System", "root", "1234");

        String sql = "insert into flights (flight_number, source, destination, total_seats, available_seats) values (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "AI201");
        ps.setString(2, "London");
        ps.setString(3, "Dubai");
        ps.setInt(4, 180);
        ps.setInt(5, 180);

        ps.executeUpdate();
        System.out.println("Flight Added Successfully!");

        con.close();
    }

}
