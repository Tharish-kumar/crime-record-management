package crimerecords.db;
import java.sql.*;



public class suspectDao {

	
	public boolean susreg(String name,int age,String gender,String address,int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="insert into suspect(name,age,gender,address,case_id) values(?,?,?,?,?)";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, name);
		pst.setInt(2, age);
		pst.setString(3, gender);
		pst.setString(4, address);
		pst.setInt(5, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
		
	}
	
	
	
	
	//Updating the Suspect Record
	
	public boolean UpdateFull(String name,int age,String gender,String address,int caseid ) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="update suspect set name=?,age=?,gender=?,address=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, name);
		pst.setInt(2, age);
		pst.setString(3, gender);
		pst.setString(4, address);
		pst.setInt(5, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
	}
	
	
	
	
	public boolean UpdateName(int caseid,String name) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="update suspect set name=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, name);
		pst.setInt(2, caseid);

		int rst=pst.executeUpdate();
		return rst>0;
		
	}
	
	
	
	public boolean UpdateAge(int caseid,int age) throws SQLException {
		
		
		Connection con=DAOconnection.getconnection();
		String query="update suspect set age=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setInt(1, age);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		return rst>0;
	}
	
	
	
	public boolean UpdateGender(int caseid,String gender) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="update suspect set gender=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, gender);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		return rst>0;
		
	}
	
	
	public boolean UpdateAddress(int caseid,String address) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="update suspect set address=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, address);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		return rst>0;
		
	}
	
	
	
	
	public void suspectSearch(int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="select * from suspect where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setInt(1, caseid);
	
		ResultSet rst=pst.executeQuery();
		
		if(rst.next()) {
			
			String name=rst.getString("name");
			int age=rst.getInt("age");
			String gender=rst.getString("gender");
			String address=rst.getString("address");
			
			
			 System.out.println("\n   ╔═════════════════════════════════════╗");
		        System.out.println("   ║      🕵️ SUSPECT RECORD FOUND       ║");
		        System.out.println("   ╚═════════════════════════════════════╝");
		        System.out.println("   🆔 Case ID : " + caseid);
		        System.out.println("   👤 Name    : " + name);
		        System.out.println("   🎂 Age     : " + age);
		        System.out.println("   ⚧  Gender  : " + gender);
		        System.out.println("   🏠 Address : " + address);
		        System.out.println("   ═══════════════════════════════════════");
		  
		}
		else {
			System.out.println("\n   ❌ No Criminal Record found for Case ID: " + caseid);
		}	
	}
	
	
	
	
	
	//----------------DELETE THE RECORD-------------------
	
	public boolean deleteSuspect(int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="delete from suspect where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setInt(1, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
	}	
	
}
