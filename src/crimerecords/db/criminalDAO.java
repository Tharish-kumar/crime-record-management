package crimerecords.db;

import java.sql.*;


public class criminalDAO {
	
	
	//Insert The New Data For the Criminals Record
	
	public boolean crime_det(String name,int age,String gender,String address,int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="insert into criminals(name,age,gender,address,case_id) values(?,?,?,?,?)";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, name);
		pst.setInt(2, caseid);
		pst.setString(3, gender);
		pst.setString(4, address);
		pst.setInt(5, caseid);
		
		int rst=pst.executeUpdate();
	
		return rst>0;
		
	}
	
	
	
	// For Update ALL the Criminals Record
	
	public boolean update_full(String cname,int age,String gender,String address ,int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="update criminals set name=?,age=?,gender=?,address=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		pst.setString(1,cname);
		pst.setInt(2,age );
		pst.setString(3, gender);
		pst.setString(4, address);
		pst.setInt(5, caseid);
		
		int rst=pst.executeUpdate();
		return rst>0;
		
	}
	
	
	
	// For Update the Name In Criminals Record
	
	public boolean UpdateName(int caseid,String sname) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="Update  criminals  set name=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, sname);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
		
	}
	
	
	// For Update the Age In Criminals Record
	
	public boolean UpdateAge(int caseid,int age) throws SQLException {
		Connection con=DAOconnection.getconnection();
		
		String query="update criminals set age=? where case_id=?;";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setInt(1, age);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
		
	}
	
	
	
	// For Update the Gender In Criminals Record
	
	public boolean UpdateGender(int caseid,String gender) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		
		String query="update criminals set gender=? where case_id=?;";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, gender);
		pst.setInt(2, caseid);

		int rst=pst.executeUpdate();
	
		return rst>0;
	}
	
	
	
	// For Update the Address In Criminals Record
	
	public boolean UpdateAddress (int caseid,String address) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		
		String query="update criminals set address=? where case_id=?;";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, address);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
	
		return rst>0;
		
	}
	
	
	
	
	public void searchCriminalDao(int caseid) throws SQLException {
	    Connection con = DAOconnection.getconnection();
	    
	    String query = "SELECT * FROM criminals WHERE case_id = ?";
	    PreparedStatement pst = con.prepareStatement(query);
	    pst.setInt(1, caseid);
	    
	    ResultSet rs = pst.executeQuery();
	    
	    if (rs.next()) {
	        // Data Found
	        String name = rs.getString("name");
	        int age = rs.getInt("age");
	        String gender = rs.getString("gender");
	        String address = rs.getString("address");
	        
	        System.out.println("\n   ╔═════════════════════════════════════╗");
	        System.out.println("   ║      🕵️ CRIMINAL RECORD FOUND       ║");
	        System.out.println("   ╚═════════════════════════════════════╝");
	        System.out.println("   🆔 Case ID : " + caseid);
	        System.out.println("   👤 Name    : " + name);
	        System.out.println("   🎂 Age     : " + age);
	        System.out.println("   ⚧  Gender  : " + gender);
	        System.out.println("   🏠 Address : " + address);
	        System.out.println("   ═══════════════════════════════════════");
	    } else {
	        // No Data Found
	        System.out.println("\n   ❌ No Criminal Record found for Case ID: " + caseid);
	    }
	}
	
	
	
	

	
	// -----------------Deleting the Criminal Record----------------
	
	public boolean deleteCriminal(int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="delete from criminals where case_id=?;";
		PreparedStatement pst=con.prepareStatement(query);
		pst.setInt(1, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
	}
	

}
