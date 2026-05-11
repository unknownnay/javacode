

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Registration
 */
@WebServlet("/Registration")
public class Registration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Registration() {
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
		String email = request.getParameter("email");
		String country = request.getParameter("country");
		
		UserBean usr = new UserBean();
		
		usr.setUsername(username);
		usr.setPassword(password);
		usr.setEmail(email);
		usr.setCountry(country);
		
		System.out.println("Records: "+ usr.toString());
		
		RegistrationDao regdao = new RegistrationDao();
		
		regdao.createUser(usr);
		response.getWriter().print("User Registered Successfully");
		
		
		/*
		regdao.readUser();
		response.getWriter().print("Data Displayed Successfully");
		
		regdao.updateUser();
		response.getWriter().print("User Password Updated Successfully");
		
		regdao.deleteUser();
		response.getWriter().print("User Deleted Successfully");
		
		*/
	}

}
