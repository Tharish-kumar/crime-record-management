package crimerecords.db;
import java.util.*;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;

public class CrimeDao {
	
	public int Registerdao(String crimetype,String crimedesc,String location,String status) throws SQLException {
		
		Connection con=DAOconnection.getconnection();
		int generatedCaseId=-1;
		
		String query="insert into crime (crime_type,crime_description,location,status) values(?,?,?,?)";
		
		PreparedStatement pst = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
		
		pst.setString(1, crimetype);
		pst.setString(2, crimedesc);
		pst.setString(3, location);
		pst.setString(4, status);
		
		int rowaffected=pst.executeUpdate();
		
		if(rowaffected>0) {
			ResultSet rst=pst.getGeneratedKeys();
			if(rst.next()) {
				generatedCaseId=rst.getInt(1);
			}
		}
		
		return generatedCaseId;
	}
	
	
	
	
// ALL RECORDS TO USER
	
	public void AllRecords() throws SQLException {
	    
	    Connection con = DAOconnection.getconnection();
	    
	    // 1. UPDATED QUERY: I added 'AS' aliases to handle duplicate names (name, age, etc.)
	    String query = "SELECT c.case_id, c.crime_type, c.crime_description, c.location, "
	                 + "o.off_name, o.off_pos, "
	                 + "v.name AS v_name, v.age AS v_age, v.gender AS v_gender, v.contact_number, v.address AS v_address, "
	                 + "s.name AS s_name, s.age AS s_age, s.gender AS s_gender, s.address AS s_address "
	                 + "FROM crime AS c "
	                 + "LEFT JOIN officer AS o ON c.case_id = o.case_id "
	                 + "LEFT JOIN victim AS v ON c.case_id = v.case_id "
	                 + "LEFT JOIN suspect AS s ON c.case_id = s.case_id";
	    
	    Statement st = con.createStatement();
	    ResultSet rs = st.executeQuery(query);
	    
	    // 2. CHECK IF EMPTY
	    if (!rs.isBeforeFirst()) {
	        System.out.println("No Crime Records Found.");
	        return;
	    }
	    
	    // 3. LOOP THROUGH RESULTS
	    while(rs.next()) {
	        
	        // --- FETCHING DATA ---
	        int caseId = rs.getInt("case_id");
	        String type = rs.getString("crime_type");
	        String desc = rs.getString("crime_description");
	        String loc = rs.getString("location");
	        
	        // Officer Info (Check for nulls automatically handled by getString)
	        String offName = rs.getString("off_name");
	        String offPos = rs.getString("off_pos");
	        
	        // Victim Info (Using the new Aliases)
	        String vName = rs.getString("v_name");
	        String vAge = rs.getString("v_age"); // Getting int as String is safer for display if null
	        String vGender = rs.getString("v_gender");
	        String vPhone = rs.getString("contact_number");
	        
	        // Suspect Info (Using the new Aliases)
	        String sName = rs.getString("s_name");
	        String sAge = rs.getString("s_age");
	        String sGender = rs.getString("s_gender");
	        
	        // --- PRINTING "CASE FILE" STYLE ---
	        System.out.println("=================================================");
	        System.out.printf(" 📂 CASE FILE #%d   [ %s ]\n", caseId, type.toUpperCase());
	        System.out.println("=================================================");
	        
	        System.out.println("📍 Location: " + loc);
	        System.out.println("📝 Description: " + desc);
	        System.out.println("-------------------------------------------------");
	        
	        // Handle Missing Officer
	        if(offName != null) {
	            System.out.println("👮 Officer In-Charge: " + offName + " (" + offPos + ")");
	        } else {
	            System.out.println("👮 Officer: [Not Assigned]");
	        }
	        
	        System.out.println("-------------------------------------------------");
	        
	        // Handle Missing Victim
	        if(vName != null) {
	            System.out.println("🤕 VICTIM DETAILS:");
	            System.out.println("   Name: " + vName + " | Age: " + vAge + " | Gender: " + vGender);
	            System.out.println("   Contact: " + vPhone);
	        } else {
	            System.out.println("🤕 VICTIM: [No Record]");
	        }
	        
	        System.out.println("-------------------------------------------------");
	        
	        // Handle Missing Suspect
	        if(sName != null) {
	            System.out.println("🕵️ SUSPECT DETAILS:");
	            System.out.println("   Name: " + sName + " | Age: " + sAge + " | Gender: " + sGender);
	        } else {
	            System.out.println("🕵️ SUSPECT: [Not Identified / Unknown]");
	        }
	        
	        System.out.println("\n"); // Empty lines between cases
	    }
	}
	
	
	
	
	
	
	
	
	//--------------------------FILE REPORT ----------------------------------------
	
	
	public  void generateFullReport(int caseid) throws SQLException, IOException {
		
		Connection con=DAOconnection.getconnection();
		
		String FileName="Full_case"+caseid+"Report.txt";
		FileWriter Writer=new FileWriter(FileName);
		
		Writer.write("=======================================================\n");
	    Writer.write("          🕵️  CONFIDENTIAL POLICE CASE FILE  🕵️      \n");
	    Writer.write("=======================================================\n\n");
	    
	    String q1="select * from crime where case_id=?";
	    PreparedStatement pst=con.prepareStatement(q1);
	    pst.setInt(1, caseid);
	    
	    ResultSet rs1=pst.executeQuery();
	    
	    if(rs1.next()) {
	    	Writer.write("--- 📁 SECTION 1: CRIME DETAILS ---\n");
	        Writer.write("   Case ID      : " + caseid + "\n");
	        Writer.write("   Type         : " + rs1.getString("crime_type") + "\n");
	        Writer.write("   Description  : " + rs1.getString("crime_description") + "\n");
	        Writer.write("   Location     : " + rs1.getString("location") + "\n");
	        Writer.write("   Status       : " + rs1.getString("status") + "\n\n");
	    }
	    else {
	    	Writer.write("   ❌ ERROR: Main Case Data Not Found.\n");
	    }
	
	   // SECTION 2 OFFICER RECORD
	    
	    String q2 = "SELECT * FROM officer WHERE case_id = ?";
	    PreparedStatement ps2 = con.prepareStatement(q2);
	    ps2.setInt(1, caseid);
	    ResultSet rs2 = ps2.executeQuery();
	    
	    Writer.write("--- 👮 SECTION 2: ASSIGNED OFFICERS ---\n");
	    boolean officerFound = false;
	    while(rs2.next()) {
	        officerFound = true;
	        Writer.write("   [Officer ID: " + rs2.getInt("officer_id") + "]\n");
	        Writer.write("   Name         : " + rs2.getString("off_name") + "\n");
	        Writer.write("   Rank         : " + rs2.getString("off_pos") + "\n");
	        Writer.write("   -----------------------------------\n");
	    }
	    if(!officerFound) Writer.write("   (No officers assigned to this case)\n");
	    Writer.write("\n");

	    // --- SECTION 3: SUSPECT DETAILS  ---
	    String q3 = "SELECT * FROM suspect WHERE case_id = ?";
	    PreparedStatement ps3 = con.prepareStatement(q3);
	    ps3.setInt(1, caseid);
	    ResultSet rs3 = ps3.executeQuery();
	    
	    Writer.write("--- 👺 SECTION 3: SUSPECTS LIST ---\n");
	    boolean suspectFound = false;
	    while(rs3.next()) {
	        suspectFound = true;
	        Writer.write("   [Suspect ID: " + rs3.getInt("suspect_id") + "]\n");
	        Writer.write("   Name         : " + rs3.getString("name") + "\n");
	        Writer.write("   Age          : " + rs3.getInt("age") + "\n");
	        Writer.write("   Gender       : " + rs3.getString("gender") + "\n");
	        Writer.write("   Address      : " + rs3.getString("address") + "\n");
	        Writer.write("   -----------------------------------\n");
	    }
	    if(!suspectFound) Writer.write("   (No suspects found)\n");
	    
	    
	    String q4 = "SELECT * FROM victim WHERE case_id = ?";
	    PreparedStatement ps4 = con.prepareStatement(q4);
	    ps4.setInt(1, caseid);
	    ResultSet rs4 = ps4.executeQuery();
	    
	    Writer.write("--- 👺 SECTION 3: VICTIM LIST ---\n");
	    boolean victimFound = false;
	    while(rs4.next()) {
	        suspectFound = true;
	        Writer.write("   [VICTIM ID: " + rs4.getInt("victim_id") + "]\n");
	        Writer.write("   Name         : " + rs4.getString("name") + "\n");
	        Writer.write("   Age          : " + rs4.getInt("age") + "\n");
	        Writer.write("   Gender       : " + rs4.getString("gender") + "\n");
	        Writer.write("   Phone No     : " + rs4.getString("contact_number") + "\n");
	        Writer.write("   Address      : " + rs4.getString("address") + "\n");
	        Writer.write("   -----------------------------------\n");
	    }
	    if(!victimFound) Writer.write("   (No suspects found)\n");

	    
	    // --- FOOTER & SAVE ---
	    Writer.write("\n=======================================================\n");
	    Writer.write("   📅 Generated on: " + new java.util.Date() + "\n");
	    Writer.write("=======================================================\n");
	    
	    Writer.close(); 
	    
	    System.out.println("\n   ✅ MASTER REPORT GENERATED SUCCESSFULLY!");
	    System.out.println("   📄 Filename: " + FileName);
	}
	
	}

