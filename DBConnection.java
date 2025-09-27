package studentManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection 
{
	static private String url="jdbc:mysql://localhost:3306/practice";
	static private String name="root";
	static private String password="Mahesh@123";
	public static Connection connection() throws SQLException, ClassNotFoundException
	{
		
		return DriverManager.getConnection(url, name, password);
	}
}
