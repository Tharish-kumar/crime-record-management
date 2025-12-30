package crimerecords.db;
import java.sql.*;

public class officerDAO {

	
	public  boolean regoff(int caseid, String offname,String offpos) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="insert into officer (off_name,off_pos,case_id) values(?,?,?)";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1,offname);
		pst.setString(2, offpos);
		pst.setInt(3,caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
		
	}
	
	
	public boolean UpdateFull(int case_id, String offname,String offpos) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="update officer set off_name=?,off_pos=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1,offname);
		pst.setString(2, offpos);
		pst.setInt(3, case_id);

		int rst=pst.executeUpdate();
		
		return rst>0;
		
	}
	
	
	
	public boolean UpdateName(int caseid,String offname) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="update officer set off_name=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, offname);
		pst.setInt(2, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
	}
	
	
	
	public boolean UpdatePosition(int caseid,String offpos) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="update officer set off_pos=? where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setString(1, offpos);
		pst.setInt(2, caseid);
		
		
		int rst=pst.executeUpdate();
		
		return rst>0;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	//----------------Searching the officer -----------------
	
	
	public void searchCriminalDao(int caseid) throws SQLException {
	    Connection con = DAOconnection.getconnection();
	    
	    String query = "SELECT * FROM officer WHERE case_id = ?";
	    PreparedStatement pst = con.prepareStatement(query);
	    pst.setInt(1, caseid);
	    
	    ResultSet rs = pst.executeQuery();
	    
	    if (rs.next()) {
	        // Data Found
	        String name = rs.getString("off_name");
	        String pos = rs.getString("off_pos");
	        
	        System.out.println("\n   ╔═════════════════════════════════════╗");
	        System.out.println("   ║      🕵️ CRIMINAL RECORD FOUND       ║");
	        System.out.println("   ╚═════════════════════════════════════╝");
	        System.out.println("   🆔 Case ID : " + caseid);
	        System.out.println("   👤 Name    : " + name);
	        System.out.println("   ⚧  Posistion  : " + pos);
	        System.out.println("   ═══════════════════════════════════════");
	    } else {
	        // No Data Found
	        System.out.println("\n   ❌ No Criminal Record found for Case ID: " + caseid);
	    }
	}
	
	
	
	
	// --------------------DELETE THE RECORD IN OFFICER-----------------
	
	public boolean deleteOfficer(int caseid) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		String query="delete from officer where case_id=?";
		
		PreparedStatement pst=con.prepareStatement(query);
		
		pst.setInt(1, caseid);
		
		int rst=pst.executeUpdate();
		
		return rst>0;
	}
	
}
