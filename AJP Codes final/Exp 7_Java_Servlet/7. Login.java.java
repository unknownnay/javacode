

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Login
 */
@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		response.getWriter().print("Client: Username - " + username);
		response.getWriter().print("<br>");
		response.getWriter().print("Client: Password - " + password);
		response.getWriter().print("<br><br>");
		
		UserDao ud = new UserDao();
		ResultSet rs = ud.readUser(username);
		try {
			while(rs.next()) {
				response.getWriter().print("Server: Username - " + rs.getString(1));
				response.getWriter().print("<br>");
				response.getWriter().print("Server: Password - " + rs.getString(2));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
}
