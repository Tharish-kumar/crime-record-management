package crimerecords.db;


import java.sql.*;

public class victimDao {
	
	public boolean  vic_Dao(String name,int age,String gender,String number,String address,int caseid) throws SQLException {
		
		
		Connection con=DAOconnection.getconnection();
		String query="insert into victim(name,age,gender,contact_number,address,case_id) values(?,?,?,?,?,?)";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, name);
		pst.setInt(2, age);
		pst.setString(3, gender);
		pst.setString(4, number);
		pst.setString(5, address);
		pst.setInt(6, caseid);
		
		int rst=pst.executeUpdate();
	
		return rst>0;
		
	}
	
	
	public boolean Updatefull(String name,int age,String gender,String number,String address,int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="update victim set name=?,age=?,gender=?,contact_number=?,address=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, name);
		pst.setInt(2, age);
		pst.setString(3, gender);
		pst.setString(4, number);
		pst.setString(5, address);
		pst.setInt(6, caseid);
		
		int rst=pst.executeUpdate();
	
		return rst>0;
		
	}
	
	
	
	public boolean Updatename (int caseid ,String name) throws SQLException {
		

		Connection con=DAOconnection.getconnection();
		String query="update victim set name=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, name);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
		
	}
	
	
	
	 
	public boolean UpdateAge  (int caseid ,int  age) throws SQLException {
		

		Connection con=DAOconnection.getconnection();
		String query="update victim set age=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setInt(1, age);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
	
	}
	
	
	
	
	public boolean UpdateGender (int caseid ,String gender) throws SQLException {
		

		Connection con=DAOconnection.getconnection();
		String query="update victim set gender=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, gender);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
		
	}
	
	
	
	
	public boolean UpdateNum (int caseid ,String  num) throws SQLException {
		

		Connection con=DAOconnection.getconnection();
		String query="update victim set contact_number=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, num);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
	
	}
	
	
	
	
	public boolean UpdateAddress (int caseid ,String address) throws SQLException {
		

		Connection con=DAOconnection.getconnection();
		String query="update victim set address=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, address);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
		
	}
	
	
	
	public void searchVictim(int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="select * from victim where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		pst.setInt(1, caseid);
	
		ResultSet rst=pst.executeQuery();
		
		if(rst.next()) {
			
			String name=rst.getString("name");
			int age=rst.getInt("age");
			String gender=rst.getString("gender");
			String number=rst.getString("contact_number");
			String address=rst.getString("address");
			
			
			System.out.println("\n   ╔═════════════════════════════════════╗");
			System.out.println("     ║      🕵️ VICTIM RECORD FOUND         ║");
			System.out.println("     ╚═════════════════════════════════════╝");
			System.out.println("   🆔 Case ID : " + caseid);
			System.out.println("   👤 Name    : " + name);
			System.out.println("   🎂 Age     : " + age);
			System.out.println("   ⚧  Gender  : " + gender);  
			System.out.println("   📞 Phone   : " + number); 
			System.out.println("   🏠 Address : " + address);
			System.out.println("   ═══════════════════════════════════════");
	        System.out.println("   ═══════════════════════════════════════");
			
		}
		else {
			System.out.println("\n   ❌ No Criminal Record found for Case ID: " + caseid);
		}
		
	}
	
	
	
	
	//--------DELETE THE RECORD------------
	
	public boolean deleteSuspect(int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="delete from victim where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setInt(1, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
	}	
	

}
