package crimerecords.model;

import java.sql.SQLException;
import java.util.Scanner;
import crimerecords.db.criminalDAO;
import crimerecords.main.InputHelper;

public class criminal {
	
	Scanner sc = new Scanner(System.in);
	
	// --- REGISTER CRIMINAL ---
	public void criminal_details(int caseid) throws SQLException {
		
		System.out.println("\n   🕵️ REGISTER CRIMINAL DETAILS");
		System.out.println("   -------------------------");
		
		System.out.print("   👉 Enter Criminal Name: ");
		String name = sc.nextLine();
		
		System.out.print("   👉 Enter Criminal Age: ");
		int age = InputHelper.readInt(sc);
		sc.nextLine(); // Clear buffer
		
		System.out.print("   👉 Enter Gender: ");
		String gender = sc.nextLine();
		
		
		System.out.print("   👉 Enter Last Known Address: ");
		String address = sc.nextLine();
		
		criminalDAO c1 = new criminalDAO();
		
		// Passing correctly to DAO
		if(c1.crime_det(name, age, gender, address, caseid)) {
			System.out.println("   -------------------------------------");
			System.out.println("   ✅ Criminal Details Registered Successfully");
			System.out.println("   -------------------------------------");
		} else {
			System.out.println("   ❌ Registration Failed.");
		}
	}
	
	
	
	
	
	
	
	// --- ----------------UPDATE CRIMINAL ----------------------------------
	public void updateCriminal(int caseid) throws SQLException {
		
		System.out.println("\n   🔄 UPDATE CRIMINAL MENU");
		System.out.println("   -------------------------");
		System.out.println("   1. Update ALL Details");
		System.out.println("   2. Update Specific Detail");
		
		System.out.print("\n   👉 Enter Choice: ");
		int option = InputHelper.readInt(sc);
		sc.nextLine(); // Clear buffer
		
		// OPTION 1: UPDATE FULL RECORD
		if(option == 1) {
			
			System.out.println("\n   --- ENTER NEW DETAILS ---");
			
			System.out.print("   👉 Enter New Name: ");
			String cname = sc.nextLine();
			
			System.out.print("   👉 Enter New Age: ");
			int age = InputHelper.readInt(sc);
			sc.nextLine(); // Clear buffer
			
			System.out.print("   👉 Enter New Gender: ");
			String gen = sc.nextLine();
			
			System.out.print("   👉 Enter New Address: ");
			String address = sc.nextLine();
			
			criminalDAO c1 = new criminalDAO();
			
			if(c1.update_full(cname, age, gen, address, caseid)) {
				System.out.println("   -------------------------------------");
				System.out.println("   ✅ Criminal Record Updated Successfully");
				System.out.println("   -------------------------------------");
			} else {
				System.out.println("   ❌ Update Failed");
			}
		}
		
		// OPTION 2: UPDATE SPECIFIC DETAIL
		else if(option == 2) {
			
			criminalDAO c2 = new criminalDAO();
			
			System.out.println("\n   --- SELECT FIELD TO UPDATE ---");
			System.out.println("   1. Name");
			System.out.println("   2. Age");
			System.out.println("   3. Gender");
			System.out.println("   4. Address");
			
			System.out.print("\n   👉 Enter Choice: ");
			int choice = InputHelper.readInt(sc);
			sc.nextLine(); // Clear buffer
			
			switch(choice) {
			
			case 1: // Name
				System.out.print("   👉 Enter New Name: ");
				String sname = sc.nextLine();
				
				if(c2.UpdateName(caseid, sname)) {
					System.out.println("   ✅ Criminal Name Updated Successfully");
				} else {
					System.out.println("   ❌ Update Failed");
				}
				break;
				
			case 2: // Age
				System.out.print("   👉 Enter New Age: ");
				int age = InputHelper.readInt(sc);
				// No extra nextLine needed here as we exit the switch, but good practice
				
				if(c2.UpdateAge(caseid, age)) {
					System.out.println("   ✅ Age Updated Successfully");
				} else {
					System.out.println("   ❌ Update Failed");
				}
				break;
				
			case 3: // Gender
				System.out.print("   👉 Enter New Gender (Male/Female): ");
				String gen = sc.nextLine().toLowerCase();
				
				if(gen.equals("male")|| gen.equals("female")) {
					if(c2.UpdateGender(caseid, gen)) {
						System.out.println("   ✅ Gender Updated Successfully");
					} else {
						System.out.println("   ❌ Update Failed");
					}
				} else {
					System.out.println("   ⚠️ Invalid Gender Input");
				}
				break;
				
			case 4: // Address
				System.out.print("   👉 Enter New Address: ");
				String address = sc.nextLine();
				
				if(c2.UpdateAddress(caseid, address)) {
					System.out.println("   ✅ Address Updated Successfully");
				} else {
					System.out.println("   ❌ Update Failed");
				}
				break;
				
			default:
				System.out.println("   ⚠️ Invalid Choice");
			}
		} else {
			System.out.println("   ⚠️ Invalid Option");
		}
	}
	
	
	
	
	
	// ------------------------Searching The Criminals------------------------------
	
	public void searchCriminal(int caseid) throws SQLException {
	    criminalDAO dao = new criminalDAO();
	    dao.searchCriminalDao(caseid);
	}
	
	
	
	
	
	//----------------------Deleting the Criminals -----------------------------
	
	public void deleteCriminal(int caseid) throws SQLException {
		
		System.out.println("   ⚠️ WARNING: This will delete all Criminals for Case " + caseid);
	    System.out.print("   ❓ Are you sure? (Type 'YES' to confirm): ");
	    
	    String confirm=sc.nextLine().toUpperCase();
	    
	    if(confirm.equals("YES")) {
	    	criminalDAO dao=new criminalDAO();
	    	boolean sucess=dao.deleteCriminal(caseid);
	    	
	    	if(sucess) {
	    		System.out.println("   ✅ Criminal Record Deleted Successfully.");
	    	}
	    	else {
	    		System.out.println("   ❌ No Criminal Record found for Case ID: " + caseid);
	    	}
	    }
	    else {
	    	System.out.println("   ❌ Deletion Cancelled.");
	    }
	}
	
}