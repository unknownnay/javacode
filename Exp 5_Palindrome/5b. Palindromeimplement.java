
import java.rmi.*;

import java.rmi.server.UnicastRemoteObject;
public class PalindromeImplement extends UnicastRemoteObject implements PalindromeInterface {

	protected PalindromeImplement() throws RemoteException {
		super();
		// TODO Auto-generated constructor stub
	}

	public boolean palindrome(String str)
	{
		String s="";
		for(int i=str.length()-1;i>=0;i--) {
			s+=str.charAt(i);
		}
		if(str.compareTo(s)==0) {
				return true;
		}
		else {
			return false;
		}
				
			 
		
	}
}