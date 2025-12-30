package crimerecords.model;

import java.sql.SQLException;
import java.util.Scanner;

import crimerecords.db.officerDAO;
import crimerecords.db.suspectDao;
import crimerecords.main.InputHelper;

public class Suspect {
	
	Scanner sc = new Scanner(System.in);
	suspectDao sus = new suspectDao();
	
	// --- REGISTER SUSPECT ---
	public void SusReg(int caseid) throws SQLException {
		
		System.out.println("\n   🕵️ REGISTER SUSPECT DETAILS");
		System.out.println("   -------------------------");
		
		System.out.print("   👉 Enter Suspect Name: ");
		String name = sc.nextLine();
		
		System.out.print("   👉 Enter Suspect Age: ");
		int age = InputHelper.readInt(sc);
		sc.nextLine(); // Clear buffer
		
		System.out.print("   👉 Enter Gender: ");
		String gender = sc.nextLine();
		
		System.out.print("   👉 Enter Address: ");
		String address = sc.nextLine();
		
		if(sus.susreg(name, age, gender, address, caseid)) {
			System.out.println("   -------------------------------------");
			System.out.println("   ✅ Suspect Details Registered Successfully");
			System.out.println("   -------------------------------------");
		} else {
			System.out.println("   ❌ Registration Failed.");
		}
	}
	
	// --- UPDATE SUSPECT ---
	public void Updatesuspect(int caseid) throws SQLException {
		
		System.out.println("\n   🔄 UPDATE SUSPECT MENU");
		System.out.println("   -------------------------");
		System.out.println("   1. Update ALL Details");
		System.out.println("   2. Update Specific Detail");
		
		System.out.print("\n   👉 Enter Choice: ");
		int choice =InputHelper.readInt(sc);
		sc.nextLine(); // Clear buffer
		
		// OPTION 1: UPDATE FULL RECORD
		if(choice == 1) {
			
			System.out.println("\n   --- ENTER NEW DETAILS ---");
			System.out.print("   👉 Enter New Name: ");
			String name = sc.nextLine();
			
			System.out.print("   👉 Enter New Age: ");
			int age = InputHelper.readInt(sc);
			sc.nextLine(); // Clear buffer
			
			System.out.print("   👉 Enter New Gender: ");
			String gender = sc.nextLine();
			
			System.out.print("   👉 Enter New Address: ");
			String address = sc.nextLine();
			
			if(sus.UpdateFull(name, age, gender, address, caseid)) {
				System.out.println("   ✅ Suspect Updated Successfully");
			} else {
				System.out.println("   ❌ Update Failed");
			}
		}
		
		// OPTION 2: UPDATE SPECIFIC DETAILS
		else if(choice == 2) {
			
			System.out.println("\n   --- SELECT FIELD TO UPDATE ---");
			System.out.println("   1. Name");
			System.out.println("   2. Age");
			System.out.println("   3. Gender");
			System.out.println("   4. Address");
			
			System.out.print("\n   👉 Enter Choice: ");
			int schoice = InputHelper.readInt(sc);
			sc.nextLine(); // Clear buffer
			
			switch(schoice) {
			
			case 1: // Name
				System.out.print("   👉 Enter New Name: ");
				String name = sc.nextLine();
				
				if(sus.UpdateName(caseid, name)) {
					System.out.println("   ✅ Name Updated");
				} else {
					System.out.println("   ❌ Update Failed");
				}
				break;
				
			case 2: // Age
				System.out.print("   👉 Enter New Age: ");
				int age = InputHelper.readInt(sc);
				
				if(sus.UpdateAge(caseid, age)) {
					System.out.println("   ✅ Age Updated");
				} else {
					System.out.println("   ❌ Update Failed");
				}
				break;
				
			case 3: // Gender
				// FIX: Removed extra sc.nextLine() here to prevent skipping
				System.out.print("   👉 Enter New Gender (Male/Female): ");
				String gender = sc.nextLine().toLowerCase();
				
				if(gender.equals("male")|| gender.equals("female")) {
					if(sus.UpdateGender(caseid, gender)) {
						System.out.println("   ✅ Gender Updated");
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
				
				if(sus.UpdateAddress(caseid, address)) {
					System.out.println("   ✅ Address Updated");
				} else {
					System.out.println("   ❌ Update Failed");
				}
				break;
				
			default:
				System.out.println("   ⚠️ Invalid Choice");
				break;
			}
		}
	}
	
	
	
	
	
	// Search the suspect
	
	public  void searchSuspect(int caseid) throws SQLException {	
		System.out.println("\n   📂 LOADING ALL CASE RECORDS...");
		
		suspectDao s1=new suspectDao();
		s1.suspectSearch(caseid);
	}
	
	
	
	
	//------------------DELETE THE RECORD-------------------
	
	public void deleteSuspect(int caseid) throws SQLException {
		
		System.out.println("   ⚠️ WARNING: This will delete all Suspect for Case " + caseid);
	    System.out.print("   ❓ Are you sure? (Type 'YES' to confirm): ");
	    
	    String confirm=sc.nextLine().toUpperCase();
	    
	    if(confirm.equals("YES")) {
	    	suspectDao dao=new suspectDao();
	    	boolean sucess=dao.deleteSuspect(caseid);
	    	
	    	if(sucess) {
	    		System.out.println("   ✅ Suspect Record Deleted Successfully.");
	    	}
	    	else {
	    		System.out.println("   ❌ No Suspect Record found for Case ID: " + caseid);
	    	}
	    }
	    else {
	    	System.out.println("   ❌ Deletion Cancelled.");
	    }
	}
}