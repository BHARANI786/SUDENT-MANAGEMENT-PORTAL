package dao;
import java.sql.*;

public class DBUtil {

	static Connection con;
	public static Connection getConnection() {
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(
		            "jdbc:mysql://localhost:3306/student_portal",
		            "root",
		            "root"
		        );
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
       
        return con;
    }
}