import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class BatchInsert {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/Airline_Reservation_System";
        String user = "root";
        String password = "1234";

        String sql = "insert into flights (flight_id, flight_number, source, destination, total_seats, available_seats) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 2);
            ps.setString(2, "AI202");
            ps.setString(3, "Chennai");
            ps.setString(4, "Bangalore");
            ps.setInt(5, 180);
            ps.setInt(6, 180);
            ps.addBatch();

            ps.setInt(1, 3);
            ps.setString(2, "AI203");
            ps.setString(3, "Hyderabad");
            ps.setString(4, "Goa");
            ps.setInt(5, 150);
            ps.setInt(6, 150);
            ps.addBatch();

            ps.executeBatch();

            System.out.println("Batch insert successful.");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}