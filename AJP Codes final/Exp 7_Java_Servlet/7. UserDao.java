import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class UserDao {
	
	Scanner sc = new Scanner(System.in);
	
	String driver = "com.mysql.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/jdbcdb";
	String user = "root";
	String pass = "";
	
	PreparedStatement pstmt = null;
	Connection con = null;
	
	public Connection createConnection() {
		
		try{
			Class.forName(driver);
			con = DriverManager.getConnection(url,user,pass);
			
		}catch(Exception e){ 
			System.out.println(e);
		}
		
		return con;
			
	}
		
	public ResultSet readUser(String str) {
		
		ResultSet rs = null;
		
		Connection con = createConnection();
				
		String query = "SELECT * FROM ClientServerData WHERE username=?";
		try {
			
			pstmt=con.prepareStatement(query);
			pstmt.setString(1, str);
			rs=pstmt.executeQuery();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		return rs;
		
	}
	
}