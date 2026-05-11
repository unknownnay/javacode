import java.sql.*;
import java.util.Scanner;


public class RegistrationDao {
	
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
	
	
	public void createUser(UserBean usr) {
		
		Connection con = createConnection();
		
		String query = "INSERT INTO ServletData VALUES (?, ?, ?, ?)";
		try {
			pstmt=con.prepareStatement(query);
			
			pstmt.setString(1, usr.getUsername());
			pstmt.setString(2, usr.getPassword());
			pstmt.setString(3, usr.getEmail());
			pstmt.setString(4, usr.getCountry());
			
			pstmt.execute();
			
			System.out.println("User Registered Successfully");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void readUser() {
		
		Connection con = createConnection();
		
		String query = "SELECT * FROM ServletData";
		try {
			pstmt=con.prepareStatement(query);
			ResultSet rs=pstmt.executeQuery();
			System.out.println("Data Recorded is as follows: ");
			System.out.println("Username " + "  Password " + "  EmailId " + "       Country");
			while(rs.next())
				System.out.println("  " + rs.getString(1)+"       "+rs.getString(2)+"       "+rs.getString(3)+"   "+rs.getString(4));
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	public void updateUser() {
		
		Connection con = createConnection();
		
		System.out.println("Enter username to update password: ");
		String un = sc.next();
		
		System.out.println("Enter new password: ");
		String pw = sc.next();
		
		String query = "UPDATE ServletData SET password=? WHERE username=?)";
		try {
			pstmt=con.prepareStatement(query);
			
			pstmt.setString(1, pw);
			pstmt.setString(2, un);
			
			pstmt.execute();
			
			System.out.println("Password Updated Successfully");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void deleteUser() {
		
		Connection con = createConnection();
		
		System.out.println("Enter username to delete record: ");
		String un = sc.next();
		
		String query = "DELETE ServletData WHERE username=?)";
		
		try {
			pstmt=con.prepareStatement(query);
		
			pstmt.setString(1, un);
			
			pstmt.execute();
			
			System.out.println("Record Deleted Successfully");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}	
}
