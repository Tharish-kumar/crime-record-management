package crimerecords.model;

import java.util.*;

import crimerecords.db.criminalDAO;
import crimerecords.db.officerDAO;
import java.sql.*;

public class Officer {
	
	Scanner sc = new Scanner(System.in);

	// --- REGISTER OFFICER ---
	public void offReg(int caseid) throws SQLException {
		
		System.out.println("\n   👮 ASSIGN OFFICER TO CASE");
		System.out.println("   -------------------------");
		
		System.out.print("   👉 Enter Officer Name: ");
		String name = sc.nextLine();
		
		System.out.print("   👉 Enter Rank/Position: ");
		String pos = sc.nextLine();
		
		// Calling DAO officer 
		officerDAO Odao = new officerDAO();
		
		if(Odao.regoff(caseid, name, pos)) {
			System.out.println("   --------------------------------------------");
			System.out.println("   ✅ Officer Assigned & Registered Successfully");
			System.out.println("   --------------------------------------------");
		} else {
			System.out.println("   ❌ Registration Failed.");
		}
	}
	
	// --- UPDATE OFFICER ---
	public void updateofficer(int caseid) throws SQLException {
		
		// Calling DAO officer 
		officerDAO o2 = new officerDAO();
		
		System.out.println("\n   🔄 UPDATE OFFICER RECORDS");
		System.out.println("   -------------------------");
		System.out.println("   1. Update ALL Details");
		System.out.println("   2. Update Specific Detail");
		
		System.out.print("\n   👉 Enter Choice: ");
		int uchoice = sc.nextInt();
		sc.nextLine(); // Clear buffer
		
		// OPTION 1: FULL UPDATE
		if(uchoice == 1) {
			
			System.out.println("\n   --- ENTER NEW DETAILS ---");
			System.out.print("   👉 Enter New Officer Name: ");
			String name = sc.nextLine();
			
			System.out.print("   👉 Enter New Position: ");
			String pos = sc.nextLine();
			
			if(o2.UpdateFull(caseid, name, pos)) {
				System.out.println("   --------------------------------------------");
				System.out.println("   ✅ Officer Details Updated Successfully");
				System.out.println("   --------------------------------------------");
			} else {
				System.out.println("   ❌ Update Failed");
			}
		}
		
		// OPTION 2: SPECIFIC UPDATE
		else if(uchoice == 2) {
			
			System.out.println("\n   --- SELECT FIELD TO UPDATE ---");
			System.out.println("   1. Update Name");
			System.out.println("   2. Update Position");
			
			System.out.print("\n   👉 Enter Choice: ");
			int dchoice = sc.nextInt();
			sc.nextLine(); // Clear buffer
			
			if(dchoice == 1) {
				System.out.print("   👉 Enter New Name: ");
				String oname = sc.nextLine();
				
				if(o2.UpdateName(caseid, oname)) {
					System.out.println("   ✅ Officer Name Updated Successfully");
				} else {
					System.out.println("   ❌ Update Failed");
				}
			}
			else if(dchoice == 2) {
				System.out.print("   👉 Enter New Position: ");
				String opos = sc.nextLine();
				
				if(o2.UpdatePosition(caseid, opos)) {
					System.out.println("   ✅ Officer Position Updated Successfully");
				} else {
					System.out.println("   ❌ Update Failed");
				}
			}
			else {
				System.out.println("   ⚠️ Invalid Choice");
			}
		}
	}
	
	
	
	
	// -------------------Searching From Officer----------
	public void searchOfficer(int caseid) throws SQLException {
		officerDAO dao=new officerDAO();
		dao.searchCriminalDao(caseid);	
	}
	
	
	
	
	
	//---------------DELETING THE RECORD USING ID------------
	
	public void deleteOfficer(int caseid) throws SQLException {
		
		System.out.println("   ⚠️ WARNING: This will delete all Officer for Case " + caseid);
	    System.out.print("   ❓ Are you sure? (Type 'YES' to confirm): ");
	    
	    String confirm=sc.nextLine().toUpperCase();
	    
	    if(confirm.equals("YES")) {
	    	officerDAO dao=new officerDAO();
	    	boolean sucess=dao.deleteOfficer(caseid);
	    	
	    	if(sucess) {
	    		System.out.println("   ✅ Officer Record Deleted Successfully.");
	    	}
	    	else {
	    		System.out.println("   ❌ No Officer Record found for Case ID: " + caseid);
	    	}
	    }
	    else {
	    	System.out.println("   ❌ Deletion Cancelled.");
	    }
	}
}