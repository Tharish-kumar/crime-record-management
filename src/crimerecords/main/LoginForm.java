package crimerecords.main;
import java.sql.SQLException;
import java.util.*;

import crimerecords.db.LoginDao;

public class LoginForm {
	
	public boolean credtinals() throws SQLException {
		Scanner sc=new Scanner(System.in);
		
		// user login deatils
		
		System.out.println("Enter the UserName");
		String username=sc.nextLine();
		
		System.out.println("Enter the Password");
		String Password=sc.nextLine();
		

		LoginDao l1=new LoginDao();
		
		if(l1.Validate(username, Password)) {
			System.out.println("Login Successful! Welcome, Officer "+username+".");
			return true;
		}
		
		return false;
	}
}
