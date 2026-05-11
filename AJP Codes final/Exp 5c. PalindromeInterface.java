
import java.rmi.*;

public interface PalindromeInterface extends Remote{
	public boolean palindrome(String str)  throws RemoteException;

}
