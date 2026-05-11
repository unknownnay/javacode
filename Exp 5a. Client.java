import java.rmi.*;

public class Client {

	public static void main(String[] args) 
	{
		PalindromeInterface hello;
		try {
			hello =(PalindromeInterface)Naming.lookup("rmi://localhost/abc");
			boolean result = hello.palindrome("engineering");
			System.out.println("Result is :" + result);
			if (result)
				System.out.println(" String is Palindrome");
			else
					System.out.println(" String is not Palindrome");
		}
		catch(Exception e) {
			System.out.println("HelloClient exception:" + e);
		}
		

	}

}
