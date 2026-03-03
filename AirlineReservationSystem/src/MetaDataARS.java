import java.sql.*;

public class MetaDataARS {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/Airline_Reservation_System";
        String user = "root";
        String password = "1234";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from flights");

            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            System.out.println("Flights Table Metadata:");
            System.out.println("-----------------------");

            for (int i = 1; i <= columnCount; i++) {
                System.out.println("Column Name : " + meta.getColumnName(i));
                System.out.println("Data Type   : " + meta.getColumnTypeName(i));
                System.out.println("Column Size : " + meta.getColumnDisplaySize(i));
                System.out.println("-----------------------");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}