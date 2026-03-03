import java.sql.*;

public class BookReservation {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/Airline_Reservation_System";
        String user = "root";
        String password = "1234";

        int flightId = 1;
        int passengerId = 1;
        String seatNumber = "A1";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            con.setAutoCommit(false);

            PreparedStatement check = con.prepareStatement(
                    "SELECT available_seats from flights WHERE flight_id=?");
            check.setInt(1, flightId);
            ResultSet rs = check.executeQuery();

            if (rs.next() && rs.getInt("available_seats") > 0) {

                PreparedStatement insert = con.prepareStatement(
                        "INSERT INTO reservations (flight_id, passenger_id, seat_number) VALUES (?, ?, ?)");
                insert.setInt(1, flightId);
                insert.setInt(2, passengerId);
                insert.setString(3, seatNumber);
                insert.executeUpdate();

                PreparedStatement update = con.prepareStatement(
                        "UPDATE flights SET available_seats = available_seats - 1 WHERE flight_id=?");
                update.setInt(1, flightId);
                update.executeUpdate();

                con.commit();
                System.out.println("Reservation successful.");

            } else {
                con.rollback();
                System.out.println("No seats available.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}