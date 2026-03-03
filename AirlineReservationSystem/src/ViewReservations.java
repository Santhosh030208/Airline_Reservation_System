import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewReservations {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/Airline_Reservation_System";
        String user = "root";
        String password = "1234";

        String query = "select * from reservations";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        "Reservation ID: " + rs.getInt("reservation_id") +
                        ", Flight ID: " + rs.getInt("flight_id") +
                        ", Passenger ID: " + rs.getInt("passenger_id") +
                        ", Seat: " + rs.getString("seat_number")
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}