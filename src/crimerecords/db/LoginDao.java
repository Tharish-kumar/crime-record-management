package crimerecords.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDao {
	
	public boolean Validate(String username,String password) throws SQLException {
		
		//query
		//String query="select * from login where username=? and password=?";
		// GOOD: Java sees 2 parameters here
		String query="select * from login where username=? and password=?";
		
		
		Connection con=DAOconnection.getconnection();  		//Connection 
		PreparedStatement pst=con.prepareStatement(query);	//? fill The Field
		
		pst.setString(1, username);
		pst.setString(2, password);
		
		ResultSet rst=pst.executeQuery();
		
		return rst.next();
		
	}
}
