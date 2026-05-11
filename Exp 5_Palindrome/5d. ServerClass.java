

import java.rmi.*;

public class ServerClass {

	public static void main(String[] args) 
	{
		try {
			PalindromeImplement pi = new PalindromeImplement();
			Naming.bind("rmi://localhost/abc", pi);
			System.out.println("Server Ready");
		}catch (Exception e) {
			System.out.println("Exception"+ e );
		}
	}

}
