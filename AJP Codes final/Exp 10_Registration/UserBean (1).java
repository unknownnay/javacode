
public class UserBean {
	
	private String username;
	private String password;
	private String email;
	private String country;
	
	public UserBean() {
		super();
	}
	
	public UserBean(String username, String password, String email, String country) {
		super();
		this.username = username;
		this.password = password;
		this.email = email;
		this.country = country;
	}

	public String getUsername() {
		return username;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getCountry() {
		return country;
	}
	
	public void setCountry(String country) {
		this.country = country;
	}

	@Override
	public String toString() {
		return "UserBean [username=" + username + ", password=" + password + ", email=" + email + ", country=" + country
				+ "]";
	}

	
}





