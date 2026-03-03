import java.sql.*;

public class ResultSetARS {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/Airline_Reservation_System";
        String user = "root";
        String password = "1234";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            Statement st = con.createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE,
                    ResultSet.CONCUR_UPDATABLE
            );

            ResultSet rs = st.executeQuery("SELECT * FROM reservations");

            while (rs.next()) {
                if (rs.getInt("reservation_id") == 1) {
                    rs.updateString("seat_number", "B2");
                    rs.updateRow();
                    System.out.println("Seat updated successfully.");
                }
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}